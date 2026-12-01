# import argparse
# from helpers import direct_answer, load_environment

# parser = argparse.ArgumentParser()
# parser.add_argument("--live", action="store_true")
# args = parser.parse_args()
# config = load_environment()
# print("키 설정:", bool(config["key"]))
# print("모델 설정:", bool(config["model"]))
# if args.live:
#     print(direct_answer("파이썬 리스트를 한 문장으로 설명해 주세요."))
# else:
#     print("실제 api 호출 없음. --live에서만 호출합니다.")

# 실제 api 연결 코드
#===========================================================================
# import os
# from openai import OpenAI
# model = os.environ["OPENAI_MODEL"]
# with OpenAI(timeout=20.0, max_retries=1) as client:
#     response = client.responses.create(
#         model=model,
#         input="리스트를 한 문장으로 설명해 주세요.",
#         max_output_tokens=600, store=False,
#     )
# print(response.output_text)

# 키,모델 설정 검증함수
#===========================================================================
# def validate_config(key, model):
#     if not key:
#         raise ValueError("OPENAI_API_KEY를 설정하세요")
#     if not model:
#         raise ValueError("OPENAI_MODEL을 설정하세요")
#     return True

# assert validate_config("fake-for-test", "example-model")
# print("configuration validation OK")

# .env에서 설정 읽기(키 값은 출력하지 않음)
#===========================================================================
import os
from dotenv import load_dotenv

load_dotenv()
key = os.getenv("OPENAI_API_KEY", "")
model = os.getenv("OPENAI_MODEL", "")
print("키:","설정됨" if key else "(없음)")
print("모델:", model or "(없음)")
print("호출 준비:", bool(key and model))
