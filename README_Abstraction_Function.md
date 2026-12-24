# Función de Abstracción

Genera la **función de abstracción** de un diagrama de clases B-UML: un archivo JSON que indica, para
cada clase del modelo, qué getter de Java lee cada atributo y cada rol navegable. Con ese archivo,
otra herramienta puede leer objetos Java y reconstruirlos como objetos del modelo.

## Requisitos

- Python 3 (probado con 3.12).
- [BESSER](https://github.com/BESSER-PEARL/BESSER), con su entorno virtual.
- Para los tests: `pytest` y [`jmespath`](https://jmespath.org).

## Configuración

Una vez por terminal, desde la raíz de este proyecto:

```bash
export BESSER_HOME=/ruta/a/BESSER
source $BESSER_HOME/venv/bin/activate
```

La primera vez, instalar las dependencias de los tests en ese entorno:

```bash
pip install pytest jmespath
```

`BESSER_HOME` es la raíz del repositorio BESSER. No hace falta definirla si BESSER está instalado como
paquete.

## Uso

### Generar la función de abstracción

```bash
PYTHONPATH=src/python python -m abstraction MODELO [-f ARCHIVO]
```

`MODELO` es un archivo `.py` B-UML que define un `DomainModel`.

| Opción | Resultado |
|---|---|
| sin `-f` | escribe `<modelo>.abstraction.json` en el directorio actual |
| `-f ARCHIVO` | escribe en `ARCHIVO` |
| `-f -` | muestra el resultado en pantalla |

Ejemplo:

```bash
PYTHONPATH=src/python python -m abstraction examples/genealogyId/genealogyId.py -f -
```

El formato del JSON está documentado al principio de
[abstraction_function.py](src/python/abstraction/abstraction_function.py).

### Generar la función de abstracción con un LLM

El módulo supone que los getters se llaman `get<Nombre>`. Si el código Java no sigue esa convención, se
puede usar el prompt [abstraction_prompt.md](prompts/abstraction_prompt.md), que además lee el código
Java. 
## Tests

Todos:

```bash
python -m pytest test/python/abstraction -v
```

Un solo archivo:

```bash
python -m pytest test/python/abstraction/test_genealogyId.py -v
```

Si BESSER no está disponible, los tests se omiten.

## Estructura

```
src/python/abstraction/    módulo que genera la función de abstracción y su línea de comandos
test/python/abstraction/   tests; los modelos que usan están en models/
examples/                  casos de ejemplo: modelo B-UML y código Java
prompts/                   prompt para generar la abstracción con un LLM
```
