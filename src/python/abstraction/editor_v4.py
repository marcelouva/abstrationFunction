"""Conversión de un diagrama del editor web de BESSER del formato v3 (elements/relationships) al v4
(nodes/edges), el único que lee BESSER desde la versión 9.

Se aplica en memoria justo antes de llamar al conversor de BESSER: los archivos del usuario no se
modifican. Sólo cubre los
diagramas de clases y de objetos. Formato: <BESSER>/docs/source/migrations/uml-v4-shape.md"""
from importlib.util import find_spec

_LEGACY_GUARD = "besser.utilities.web_modeling_editor.backend.services.validators.legacy_format"
_STEREOTYPES = {"Class": None, "AbstractClass": "Abstract", "Interface": "Interface", "Enumeration": "Enumeration"}
_NODE_TYPES = dict({t: "class" for t in _STEREOTYPES}, Package="package", ObjectName="objectName")
_MEMBER_TYPES = {"ClassAttribute": "attributes", "ObjectAttribute": "attributes",
                 "ClassMethod": "methods", "ObjectMethod": "methods"}
_STRUCTURE = ("id", "type", "owner", "bounds", "attributes", "methods")     # en v4 no van en 'data'


def for_besser(diagram: dict) -> dict:
    """El diagrama en el formato que lee el BESSER importable: v4, o sin cambios si es uno anterior."""
    return to_v4(diagram) if find_spec(_LEGACY_GUARD) else diagram


def to_v4(diagram: dict) -> dict:
    """Copia del diagrama con su modelo en v4; si ya no es v3, el mismo diagrama."""
    model = diagram["model"]
    if "elements" not in model:
        return diagram
    v4 = {k: v for k, v in model.items() if k not in ("elements", "relationships")}
    v4.update(version="4.0.0", nodes=_nodes(model["elements"]),
              edges=[_edge(k, r) for k, r in model.get("relationships", {}).items()])
    return dict(diagram, model=v4)


def _nodes(elements: dict) -> list:
    members = {"attributes": {}, "methods": {}}              # id del dueño -> filas, en el orden de elements
    for key, e in elements.items():
        if e["type"] in _MEMBER_TYPES:
            row = {k: v for k, v in e.items() if k not in ("type", "owner", "bounds")}
            members[_MEMBER_TYPES[e["type"]]].setdefault(e["owner"], []).append(dict(row, id=key))
    return [_node(key, e, members, elements) for key, e in elements.items() if e["type"] not in _MEMBER_TYPES]


def _node(key: str, e: dict, members: dict, elements: dict) -> dict:
    data = {k: v for k, v in e.items() if k not in _STRUCTURE}
    if e["type"] in _STEREOTYPES:
        data["stereotype"] = _STEREOTYPES[e["type"]]
    if e["type"] == "ClassOCLConstraint":
        data["expression"] = data.pop("constraint", "")
    if e["type"] in _STEREOTYPES or e["type"] == "ObjectName":
        for kind, by_owner in members.items():
            rows = by_owner.get(key, [])
            order = {k: i for i, k in enumerate(e.get(kind) or [])}
            data[kind] = sorted(rows, key=lambda row: order.get(row["id"], len(order)))
    box = e.get("bounds") or {"x": 0, "y": 0, "width": 0, "height": 0}
    size = {"width": box["width"], "height": box["height"]}
    node = {"id": key, "type": _NODE_TYPES.get(e["type"], e["type"]), "data": data,
            "position": {"x": box["x"], "y": box["y"]}, "measured": size, **size}
    if e.get("owner") in elements:
        node["parentId"] = e["owner"]
    return node


def _edge(key: str, r: dict) -> dict:
    data = {k: v for k, v in r.items() if k not in ("id", "type", "owner", "bounds", "path", "source", "target")}
    data["points"] = r.get("path") or []
    for side in ("source", "target"):
        for field in ("role", "multiplicity", "navigable"):
            if field in r[side]:
                data[side + field.capitalize()] = r[side][field]
    return {"id": key, "type": r["type"], "data": data,
            "source": r["source"]["element"], "target": r["target"]["element"],
            "sourceHandle": r["source"].get("direction"), "targetHandle": r["target"].get("direction")}
