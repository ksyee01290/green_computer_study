from llama_index.core import VectorStoreIndex
from llama_index.core.embeddings import MockEmbedding
from llama_index.core.node_parser import SentenceSplitter
from helpers import sample_documents

documents = sample_documents()
splitter = SentenceSplitter(chunk_size=128, chunk_overlap=16)
index = VectorStoreIndex.from_documents(
    documents, embed_model=MockEmbedding(embed_dim=8),
    transformations=[splitter]
)
nodes = index.as_retriever(similarity_top_k=2).retrieve("반품 기한")
print("변환 노드 수:", len(nodes))
print("모의 벡터이므로 의미 검색 품질을 평가하지 않습니다.")

# similarity_top_k = 2 이건 상위 2개의 값을 반환해준다는거 .retrieve() 기반으로
# embed_dim = 8 이건 8차원 백터를 생성할때 사용 주로 생성형ai에 추천한다.
# chunk_overlap = 16 여기부분은 byte단위로 작용한다.
# chunk_size = 128 마음대로 청크사이즈를 바꿀수있지만 컴퓨터 환경을 잘이해하고 바꿔야한다.