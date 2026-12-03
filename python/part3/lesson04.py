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

#====================================================================================
from pathlib import Path
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
from helpers import html_text
root = Path(__file__).resolve().parents[2] / "data"
text = html_text((root/"sample_page.html").read_text(encoding="utf-8"))
assert "상담" in text
assert "alert("not in text
print(text)

#=====================================================================================
import sys
from pathlib import Path
sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
from pypdf import PdfReader
from helpers import html_text

pdf_path = Path(__file__).resolve().parents[2] / "data" / "sample_policy.pdf"
reader = PdfReader(str(pdf_path))
print("쪽 수:", len(reader.pages))
print(reader.pages[0].extract_text().strip()[:60])
html = ("<html><body><nav>메뉴</nav><main><h1>공지</h1>"
        "<p>상담은 평일에 운영합니다.</p></main><")