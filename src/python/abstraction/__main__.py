#!/usr/bin/env python3
"""Genera la función de abstracción (.json) de un diagrama de clases B-UML.

Para cada clase del modelo, qué getter Java lee cada atributo y cada rol navegable. El formato está
documentado en abstraction/abstraction_function.py.

Uso:
    PYTHONPATH=src/python python -m abstraction MODELO [-f ARCHIVO]

MODELO es un .py B-UML (define un DomainModel) o un .json del editor web (proyecto o diagrama de
clases). Sin -f se escribe <modelo>.abstraction.json en el directorio actual; con -f - se escribe en
la salida estándar.

Necesita BESSER: el paquete instalado, o BESSER_HOME con la raíz del repositorio.
"""
import argparse
import sys


def main(argv=None) -> int:
    parser = argparse.ArgumentParser(prog="python -m abstraction", description=__doc__.split("\n")[1])
    parser.add_argument("model", help="modelo B-UML .py o .json del editor web (proyecto o diagrama de clases)")
    parser.add_argument("-f", "--file",
                        help="archivo de salida; '-' = salida estándar (por defecto <modelo>.abstraction.json)")
    args = parser.parse_args(argv)

    try:
        from abstraction.abstraction_function import AbstractionError, abstraction, default_output, load_model, to_json
    except ImportError as e:
        print(f"error: {e}", file=sys.stderr)
        return 1
    try:
        text = to_json(abstraction(load_model(args.model)))
    except (AbstractionError, OSError) as e:
        print(f"error: {e}", file=sys.stderr)
        return 1

    path = args.file or default_output(args.model)
    if path == "-":
        sys.stdout.write(text)
        return 0
    with open(path, "w", encoding="utf-8") as f:
        f.write(text)
    print(f"función de abstracción -> {path}", file=sys.stderr)
    return 0


if __name__ == "__main__":
    sys.exit(main())
