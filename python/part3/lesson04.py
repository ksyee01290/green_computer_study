from pathlib import Path
import argparse
from llama_index.core import SimpleDirectoryReader
from helpers import html_text, fetch_example_web

root = Path(__file__).resolve().parents[1] / "data"
documents = SimpleDirectoryReader(
    input_files = [str(root / "sample_policy.pdf")]
).load_data()
print("PDF 문서 수:", len(documents))
print(html_text((root / "sample_page.html").read_text(encoding="utf-8")))
parser = argparse.ArgumentParser()

#add_argument = 실행 시 전달 여부에 따라 True 또는 False를 저장하는 코드
parser.add_argument("--web", action="store_true")
if parser.parse_args().web:
    print(fetch_example_web()[:200])
    