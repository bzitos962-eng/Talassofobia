"""Gera lula_gigante.bbmodel (versao de fundo) a partir de gerar_lula_v2.py."""
import os, runpy
os.environ["LULA_GIGANTE"] = "1"
runpy.run_path(os.path.join(os.path.dirname(os.path.abspath(__file__)), "gerar_lula_v2.py"), run_name="__main__")