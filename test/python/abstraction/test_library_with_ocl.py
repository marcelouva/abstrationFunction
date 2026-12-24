"""Tests de la función de abstracción del modelo library_with_ocl.

    Library(name: str, web_page: str, address: str, telephone: str)
    Book(title: str, pages: int, stock: int, price: float, release: date, genre: Genre)
    Author(name: str, birth: date)

    Library.books [0..*] <-> Book.library [1..*]    books
    Author.books  [0..*] <-> Book.authors [1..*]    books_1

El rol books aparece en Library y en Author, pero en asociaciones distintas.

    $BESSER_HOME/venv/bin/python -m pytest test/python/abstraction/test_library_with_ocl.py -v   (desde la raíz)
"""
from pathlib import Path

import jmespath
import pytest

function = pytest.importorskip("abstraction.abstraction_function", reason="BESSER no está instalado")

MODEL = Path(__file__).parent / "models" / "library_with_ocl.py"
ROLE_DATA = "[type, multiplicity, getter, opposite, association, inherited_from]"


# ---------------------------------------------------------------- 1. carga del modelo
@pytest.fixture(scope="module")
def get():
    """Carga el modelo y devuelve get(ruta), que lee un valor de su función de abstracción.
    Si la ruta no existe, get devuelve None."""
    abstraction = function.abstraction(function.load_model(str(MODEL)))
    return lambda path: jmespath.search(path, abstraction)


# ---------------------------------------------------------------- 2. claves y valores
def test_classes(get):
    assert sorted(get("keys(classes)")) == ["Author", "Book", "Library"]


@pytest.mark.parametrize("name", ["Author", "Book", "Library"])
def test_no_class_is_abstract_or_extends(get, name):
    assert get(f"classes.{name}.abstract") is False
    assert get(f"classes.{name}.extends") == []


def test_enumerations(get):
    assert get("enumerations") == {
        "Genre": {
            "implemented_by": "Genre.java",
            "literals": ["Adventure", "Cookbooks", "Fantasy", "History", "Horror",
                         "Philosophy", "Poetry", "Romance", "Technology", "Thriller"],
        },
    }


def test_library_attributes(get):
    assert get("classes.Library.attributes") == {
        "name": {"type": "str", "getter": "getName"},
        "web_page": {"type": "str", "getter": "getWeb_page"},
        "address": {"type": "str", "getter": "getAddress"},
        "telephone": {"type": "str", "getter": "getTelephone"},
    }


def test_book_attributes(get):
    assert get("classes.Book.attributes") == {
        "title": {"type": "str", "getter": "getTitle"},
        "pages": {"type": "int", "getter": "getPages"},
        "stock": {"type": "int", "getter": "getStock"},
        "price": {"type": "float", "getter": "getPrice"},
        "release": {"type": "date", "getter": "getRelease"},
        "genre": {"type": "Genre", "getter": "getGenre"},
    }


def test_author_attributes(get):
    assert get("classes.Author.attributes") == {
        "name": {"type": "str", "getter": "getName"},
        "birth": {"type": "date", "getter": "getBirth"},
    }


def test_role_names(get):
    assert sorted(get("keys(classes.Library.associations)")) == ["books"]
    assert sorted(get("keys(classes.Book.associations)")) == ["authors", "library"]
    assert sorted(get("keys(classes.Author.associations)")) == ["books"]


@pytest.mark.parametrize("cls, role, expected", [
    ("Library", "books", ["Book", "0..*", "getBooks", "library", "books", None]),
    ("Book", "library", ["Library", "1..*", "getLibrary", "books", "books", None]),
    ("Book", "authors", ["Author", "1..*", "getAuthors", "books", "books_1", None]),
    ("Author", "books", ["Book", "0..*", "getBooks", "authors", "books_1", None]),
])
def test_role(get, cls, role, expected):
    assert get(f"classes.{cls}.associations.{role}.{ROLE_DATA}") == expected
