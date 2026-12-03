from pathlib import Path
from llama_index.core import SimpleDirectoryReader

folder =Path(__file__).resolve().parents[1] / "data" / "policies"
files = sorted(str(path) for path in folder.glob("*.txt"))
documents = SimpleDirectoryReader(
    input_files=files, encoding="utf-8", errors="strict"
).load_data()
print("문서 수:", len(documents))
for document in documents:
    print(document.metadata.get("file_name"), document.text[:60])

#====================================================================
from pathlib import Path
from llama_index.core import SimpleDirectoryReader
root = Path(__file__).resolve().parents[2] / "data" / "policies"
files = [str(root / "delivery.txt"), str(root / "returns.txt")]
docs = SimpleDirectoryReader(input_files=files).load_data()
for doc in docs:
    print(doc.metadata.get("file_name"), len(doc.text))
    assert len(docs) == 2

#====================================================================
from pathlib import Path
from llama_index.core import SimpleDirectoryReader

folder = Path(__file__).resolve().parents[1] / "data" / "policies"
reader = SimpleDirectoryReader(input_dir=str(folder), required_exts=[".txt"],
                               encoding="utf-8")
documents = reader.load_data()
for document in sorted(documents, key=lambda doc: doc.metadata["file_name"]):
    first_line = document.text.splitlines()[0]
    print(document.metadata["file_name"], "|", first_line, "|", len(document.text), "글자")
