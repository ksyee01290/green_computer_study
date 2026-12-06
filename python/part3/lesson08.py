from tempfile import TemporaryDirectory
from llama_index.core import StorageContext, load_index_from_storage
from helpers import build_index, make_models, sample_documents

llm, embed = make_models("demo")
index = build_index(sample_documents(), embed)
with TemporaryDirectory() as folder:
    index.storage_context.persist(persist_dir=folder)
    context = StorageContext.from_defaults(persist_dir=folder)
    loaded = load_index_from_storage(context, embed_model=embed)
    response = loaded.as_query_engine(llm=llm).query("배송 준비")
    print("근거 수:", len(response.source_nodes))
print("임시 저장 로드 완료")