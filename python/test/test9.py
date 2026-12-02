import sys
from pathlib import Path
from helpers import lexical_answer, sample_documents
from llama_index.core import SimpleDirectoryReader

#9-1번
folder =Path(__file__).resolve().parents[1] / "data" / "policies"
files = sorted(str(path) for path in folder.glob("*.txt"))
documents = SimpleDirectoryReader(
    input_files=files, encoding="utf-8", errors="strict"
).load_data()
for document in documents:
    print(document.metadata.get("file_name"), document.text[:60])

#9-2번
documentes = sample_documents()
question = "상담 시간"
result = lexical_answer(documentes, question)
print("질문: ",question)
print("근거 문서: ", [source["name"] for source in result["sources"]])
if result['answer']:
    evidence = result["sources"][0]["text"].splitlines()[1]
    prompt = f"다음 근거만 사용해 답하세요. \n근거: {evidence}\n질문: {question}"
else:
    prompt = "찾을수 없습니다. 그거를가져오세요!!"

print(prompt)