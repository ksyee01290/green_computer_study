# 예제1
#=================================================================================
from helpers import lexical_answer, sample_documents

documents = sample_documents()
result = lexical_answer(documents, "반품 기한")
print(result["answer"])
print([source["name"] for source in result["sources"]])
unknown = lexical_answer(documents, "화성 중력")
print(unknown["answer"])

# 예제2 네 질문의 근거 문서 확인
#=================================================================================
from pathlib import Path
import sys
sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
from helpers import lexical_answer, sample_documents
docs = sample_documents()
for question in ["반품 기한", "배송 준비","상담 시간","화성 중력"]:
    result = lexical_answer(docs, question)
    print(question, [s["name"] for s in result["sources"]])

# 예제3 검색한 근거로 llm에 보낼 프롬프트 만들기
#=================================================================================
import sys
from pathlib import Path
sys.path.insert(0, str(Path(__file__).resolve().parents[1]))
from helpers import lexical_answer, sample_documents

documents = sample_documents()
question = "상담 시간"
result = lexical_answer(documents, question)
print("질문: ",question)
print("근거 문서: ", [source["name"] for source in result["sources"]])
evidence = result["sources"][0]["text"].splitlines()[1]
prompt = f"다음 근거만 사용해 답하세요. \n근거: {evidence}\n질문: {question}"
print(prompt)