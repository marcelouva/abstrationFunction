"""Tests de la función de abstracción sobre el modelo library_with_ocl (models/library_with_ocl.json).

El modelo es un proyecto .json del editor web de BESSER; se carga con load_model y se calcula su
función de abstracción una sola vez. Los valores esperados están al principio del archivo, escritos a
mano a partir del modelo:

    enum Genre {Adventure, Cookbooks, Fantasy, History, Horror, Philosophy, Poetry, Romance, Technology, Thriller}
    Library(name: str, web_page: str, address: str, telephone: str)
    Book(title: str, pages: int, stock: int, price: float, release: date, genre: Genre)
    Author(name: str, birth: date)

    Library.books [0..*] <-> Book.library [1..*]    books     (los dos extremos navegables)
    Author.books  [0..*] <-> Book.authors [1..*]    books_1   (los dos extremos navegables)

El rol books aparece en Library y en Author, pero en asociaciones distintas.

Necesitan BESSER importable (el python del entorno virtual de BESSER, o BESSER_HOME); si no está,
se omiten.

    $BESSER_HOME/venv/bin/python -m unittest discover -s test/python/abstraction -v   (desde la raíz)
"""
import os
import sys
import unittest

HERE = os.path.dirname(os.path.abspath(__file__))
ROOT = os.path.dirname(os.path.dirname(os.path.dirname(HERE)))
sys.path.insert(0, os.path.join(ROOT, "src", "python"))

try:
    from abstraction import function
    HAS_BESSER = True
except ImportError:
    HAS_BESSER = False

MODEL = os.path.join(HERE, "models", "library_with_ocl.json")

# ------------------------------------------------------------------ lo esperado del modelo
CLASSES = ("Author", "Book", "Library")

ENUMERATIONS = {
    "Genre": ["Adventure", "Cookbooks", "Fantasy", "History", "Horror",
              "Philosophy", "Poetry", "Romance", "Technology", "Thriller"],
}

ATTRIBUTE_GETTERS = {
    "Library": {
        "address": "getAddress",
        "name": "getName",
        "telephone": "getTelephone",
        "web_page": "getWeb_page",
    },
    "Book": {
        "genre": "getGenre",
        "pages": "getPages",
        "price": "getPrice",
        "release": "getRelease",
        "stock": "getStock",
        "title": "getTitle",
    },
    "Author": {
        "birth": "getBirth",
        "name": "getName",
    },
}

ATTRIBUTE_TYPES = {
    "Library": {"address": "str", "name": "str", "telephone": "str", "web_page": "str"},
    "Book": {"genre": "Genre", "pages": "int", "price": "float", "release": "date", "stock": "int", "title": "str"},
    "Author": {"birth": "date", "name": "str"},
}


def role(type_, multiplicity, getter, opposite, association):
    return {"type": type_, "multiplicity": multiplicity, "getter": getter, "opposite": opposite,
            "association": association, "inherited_from": None}


ROLES = {
    "Library": {
        "books": role("Book", "0..*", "getBooks", "library", "books"),
    },
    "Book": {
        "authors": role("Author", "1..*", "getAuthors", "books", "books_1"),
        "library": role("Library", "1..*", "getLibrary", "books", "books"),
    },
    "Author": {
        "books": role("Book", "0..*", "getBooks", "authors", "books_1"),
    },
}


@unittest.skipUnless(HAS_BESSER, "BESSER no está instalado")
class LibraryWithOclAbstractionTest(unittest.TestCase):
    @classmethod
    def setUpClass(cls):
        cls.model = function.load_model(MODEL)
        cls.abstraction = function.abstraction(cls.model)

    # ------------------------------------------------------------ ayudas
    def abstracted_class(self, name: str) -> dict:
        self.assertIn(name, self.abstraction["classes"], f"la clase {name} no está en la función de abstracción")
        return self.abstraction["classes"][name]

    def model_attribute_names(self, class_name: str) -> set:
        """Los atributos que la clase declara en el modelo B-UML."""
        return {attr.name for attr in self.model.get_class_by_name(class_name).attributes}

    def attribute_getters(self, class_name: str) -> dict:
        return {name: spec["getter"] for name, spec in self.abstracted_class(class_name)["attributes"].items()}

    def role_getters(self, class_name: str) -> dict:
        return {role: spec["getter"] for role, spec in self.abstracted_class(class_name)["associations"].items()}

    def role_multiplicities(self, class_name: str) -> dict:
        return {role: spec["multiplicity"]
                for role, spec in self.abstracted_class(class_name)["associations"].items()}

    # ------------------------------------------------------------ clases y enumeraciones
    def test_all_classes_are_found(self):
        self.assertEqual(set(self.abstraction["classes"]), set(CLASSES))

    def test_no_class_is_abstract_or_extends(self):
        for name in CLASSES:
            with self.subTest(clase=name):
                self.assertFalse(self.abstracted_class(name)["abstract"])
                self.assertEqual(self.abstracted_class(name)["extends"], [])

    def test_enumerations(self):
        """Genre con sus literales, ordenados."""
        self.assertEqual(self.abstraction["enumerations"], ENUMERATIONS)

    # ------------------------------------------------------------ atributos
    def test_library_attributes_are_found(self):
        """La función de abstracción tiene todos los atributos de Library del modelo, y ninguno más."""
        found = set(self.abstracted_class("Library")["attributes"])
        self.assertEqual(found, self.model_attribute_names("Library"))
        self.assertEqual(found, set(ATTRIBUTE_GETTERS["Library"]))

    def test_book_attributes_are_found(self):
        found = set(self.abstracted_class("Book")["attributes"])
        self.assertEqual(found, self.model_attribute_names("Book"))
        self.assertEqual(found, set(ATTRIBUTE_GETTERS["Book"]))

    def test_author_attributes_are_found(self):
        found = set(self.abstracted_class("Author")["attributes"])
        self.assertEqual(found, self.model_attribute_names("Author"))
        self.assertEqual(found, set(ATTRIBUTE_GETTERS["Author"]))

    def test_library_attribute_getters(self):
        self.assertEqual(self.attribute_getters("Library"), ATTRIBUTE_GETTERS["Library"])

    def test_book_attribute_getters(self):
        self.assertEqual(self.attribute_getters("Book"), ATTRIBUTE_GETTERS["Book"])

    def test_author_attribute_getters(self):
        self.assertEqual(self.attribute_getters("Author"), ATTRIBUTE_GETTERS["Author"])

    def test_attribute_types(self):
        """Tipos B-UML: primitivos (str, int, float, date) y la enumeración Genre."""
        for name in CLASSES:
            with self.subTest(clase=name):
                attributes = self.abstracted_class(name)["attributes"]
                self.assertEqual({attr: spec["type"] for attr, spec in attributes.items()}, ATTRIBUTE_TYPES[name])

    # ------------------------------------------------------------ relaciones
    def test_library_roles_are_found(self):
        """Library navega hacia sus libros."""
        self.assertEqual(set(self.abstracted_class("Library")["associations"]), set(ROLES["Library"]))

    def test_book_roles_are_found(self):
        """Book navega hacia sus autores y hacia sus bibliotecas."""
        self.assertEqual(set(self.abstracted_class("Book")["associations"]), set(ROLES["Book"]))

    def test_author_roles_are_found(self):
        """Author navega hacia sus libros."""
        self.assertEqual(set(self.abstracted_class("Author")["associations"]), set(ROLES["Author"]))

    def test_library_role_getters(self):
        self.assertEqual(self.role_getters("Library"), {"books": "getBooks"})

    def test_book_role_getters(self):
        self.assertEqual(self.role_getters("Book"), {"authors": "getAuthors", "library": "getLibrary"})

    def test_author_role_getters(self):
        self.assertEqual(self.role_getters("Author"), {"books": "getBooks"})

    def test_roles(self):
        """Cada rol de cada clase, completo: tipo, multiplicidad, getter, opuesto, asociación y origen."""
        for name in CLASSES:
            with self.subTest(clase=name):
                self.assertEqual(self.abstracted_class(name)["associations"], ROLES[name])

    def test_same_role_name_in_different_associations(self):
        """Library.books y Author.books se llaman igual pero son de asociaciones distintas."""
        library_books = self.abstracted_class("Library")["associations"]["books"]
        author_books = self.abstracted_class("Author")["associations"]["books"]
        self.assertEqual((library_books["association"], library_books["opposite"]), ("books", "library"))
        self.assertEqual((author_books["association"], author_books["opposite"]), ("books_1", "authors"))

    def test_opposites_are_symmetric(self):
        """Si A.x tiene opuesto y en B, entonces B.y tiene opuesto x, en la misma asociación."""
        for name in CLASSES:
            for rol, spec in self.abstracted_class(name)["associations"].items():
                with self.subTest(clase=name, rol=rol):
                    back = self.abstracted_class(spec["type"])["associations"][spec["opposite"]]
                    self.assertEqual((back["type"], back["opposite"], back["association"]),
                                     (name, rol, spec["association"]))

    # ------------------------------------------------------------ multiplicidades
    def test_library_role_multiplicities(self):
        """Una biblioteca tiene cero o más libros."""
        self.assertEqual(self.role_multiplicities("Library"), {"books": "0..*"})

    def test_book_role_multiplicities(self):
        """Un libro tiene al menos un autor y está en al menos una biblioteca."""
        self.assertEqual(self.role_multiplicities("Book"), {"authors": "1..*", "library": "1..*"})

    def test_author_role_multiplicities(self):
        """Un autor tiene cero o más libros."""
        self.assertEqual(self.role_multiplicities("Author"), {"books": "0..*"})


if __name__ == "__main__":
    unittest.main()
