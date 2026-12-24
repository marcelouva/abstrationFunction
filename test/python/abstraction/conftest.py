"""Configuración de pytest: permite importar el paquete abstraction desde src/python."""
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[3]
sys.path.insert(0, str(ROOT / "src" / "python"))
