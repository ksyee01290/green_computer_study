import pandas as pd
import streamlit as st

from com import parse_sales, summarize
from pathlib import Path

st.set_page_config(page_title="미니 POS & 매출 대시보드", layout="wide")
st.title("🏪올인원 미니 POS & 매출 분석기")
st.write("**학습 목표**: 입력(`form`), 상태 유지(`session_state`), 캐싱(`cache_data`), 데이터 시각화를 하나로 통합합니다.")


#2.3 데코레이터
@st.cache_data(ttl=60)
def get_cached_summary(rows):
    return summarize(rows)

# ===========================================사이드바====================================================================
st.sidebar.subheader("⚙️ 데이터 관리")
uploaded = st.sidebar.file_uploader("추가 매출 CSV 업로드 (UTF-8)", type=["csv"])
sample_path = Path(__file__).resolve().parents[1] / "data" / "article.csv"
raw = uploaded.getvalue() if uploaded is not None else sample_path.read_bytes()

if "pos_order" not in st.session_state:
    st.session_state.pos_order = []

base_rows = parse_sales(raw)
posorder = st.session_state.pos_order
all_rows = base_rows + posorder

if uploaded is not None:
    nomal = [
            {"product": "book", "quantity": 2, "price": 12000}, 
            {"product": "pen", "quantity": 5, "price": 1500}
        ]
    st.info("표시할 데이터가 없음 기본값을 표현합니다.")
    st.sidebar.dataframe(nomal)

else:
    try:
        st.sidebar.dataframe(all_rows)
        st.sidebar.success(f"CSV에서 {len(all_rows)}행을 불러왔습니다.")
    except ValueError as exc:
        st.error(str(exc))
        st.stop()

#3.3 캐시초기화
if st.sidebar.button("함수 캐시 지우기"):
    get_cached_summary.clear()
    st.sidebar.success("캐시를 초기화했습니다.")
if st.sidebar.button("POS 입력 내역 초기화"):
    st.session_state.pos_order = []
    st.sidebar.warning("현장 주문 내역이 초기화되었습니다.")

#=================================================================================================================
# st.sidebar.header("⚙️ 데이터 관리")
# if "pos_order" not in st.session_state:
#     st.session_state.pos_order = []

# uploaded = st.sidebar.file_uploader("추가 매출 CSV 업로드 (UTF-8)", type=["csv"])
# sample_path = Path(__file__).resolve().parents[1] / "data" / "sales.csv"
# raw = uploaded.getvalue() if uploaded is not None else sample_path.read_bytes()

# if uploaded is not None:
#     nomal = [
#             {"product": "book", "quantity": 2, "price": 12000}, 
#             {"product": "pen", "quantity": 5, "price": 1500}
#         ]
#     st.info("표시할 데이터가 없음 기본값을 표현합니다.")
#     st.sidebar.dataframe(nomal)

# else:
#     try:
#         base_rows = parse_sales(raw)
#         posorder = st.session_state.pos_order
#         all_rows = base_rows + posorder
        
#         st.sidebar.dataframe(all_rows)
#         st.sidebar.success(f"CSV에서 {len(base_rows)}행을 불러왔습니다.")
#     except ValueError as exc:
#         st.error(str(exc))
#         st.stop()

# print(type(base_rows))
# print(type(posorder))
# #+ st.session_state.pos_orders

# #3.3 캐시초기화
# if st.sidebar.button("함수 캐시 지우기"):
#     get_cached_summary.clear()
#     st.sidebar.success("캐시를 초기화했습니다.")
# if st.sidebar.button("POS 입력 내역 초기화"):
#     st.session_state.pos_order = []
#     st.sidebar.warning("현장 주문 내역이 초기화되었습니다.")

#============================================메인 페이지=========================================================================

tab1,tab2,tab3,tab4 = st.tabs(["📊 매출 대시보드","💳 POS 주문 입력","💬 매출 도우미 챗봇","🏬재고/물품 대여 관리"])

with tab1:
    st.subheader("매출 대시보드")
    choices = ["전체"] + sorted({row["product"] for row in all_rows})
    selected = st.selectbox("상품", choices)
    filtered = all_rows if selected == "전체" else[
        row for row in all_rows if row["product"] == selected
    ]
    summary = get_cached_summary(filtered)

    col1, col2, col3 = st.columns(3)
    with col1:
        st.metric("총매출", f"{summary['revenue']:,}원")
    with col2:
        st.metric("총 판매 수량", f"{summary['quantity']:,}개")
    with col3:
        st.metric("거래 건수", f"{len(filtered)}건")

    left, right = st.columns([1.2,1])
    with left:
        st.subheader("상세 거래 내역")
        if filtered:
            df = pd.DataFrame(filtered)
            df["subtotal"] = df["quantity"] * df["price"]
            st.dataframe(df, use_container_width=True, hide_index=True)
        else:
            st.info("표시할 데이터가 없습니다.")
    with right:
        st.subheader("상품별 매출 비중")
        if summary["by_product"]:
            st.bar_chart(summary["by_product"])

with tab2:
    st.subheader("신규 현장 주문 등록")
    with st.form("pos_form", clear_on_submit=True):
        p_name = st.text_input("상품명 (1~40자)")
        c1, c2 = st.columns(2)
        with c1:
            p_qty = c1.number_input("수량",min_value=1, max_value=1000, value=1)
        with c2:
            p_price = c2.number_input("단가 (원)", min_value=100, max_value=1_000_000, value=5000, step=500)
        submitted = st.form_submit_button("주문 추가")
    if submitted:
        clean_name = p_name.strip()
        if not clean_name or len(clean_name) > 40:
            st.error("상품명은 공백 제외 1~40글자로 입력하세요.")
        else:
            posorder.append({"product": clean_name, "quantity": int(p_qty), "price":int(p_price)})
            st.success(f"'{clean_name}' {p_qty}개 (총{p_qty * p_price:,}원) 주문이 등록되었습니다! 대시보드 탭에서 확인하세요.")

with tab3:
    st.subheader("데이터 기반 간단 Q&A")
    total_summary = get_cached_summary(all_rows)
    best = max(total_summary["by_product"].items(), key=lambda x: x[1])
    answer = {
        ("총매출","매출"):
            f"현재 누적 총맴출은 **{total_summary['revenue']:,}원**입니다.",
        ("인기","가장","상품"):
            f"매출 1위 상품은**{best[0]}**이며, 총 **{best[1]:,}원**의 매출을 기록했습니다.",
        ("수량","건수"):
            f"총 거래 건수는 **{len(all_rows)}건**, 총판매 수량은 **{total_summary['quantity']:,}개**입니다."
    }

    if "messages" not in st.session_state:
        st.session_state.messages = []
        st.session_state.messages.append({
                "role": "assistant", "content": "안녕하세요! '총매출', '인기상품', '주문건수' 등을 물어보세요."
            })
        
    if st.button("대화 지우기"):
        st.session_state.messages = []

    question = st.chat_input("질문")
    if question:
        reply = "질문을 이해하지 못했습니다. **'총매출'**, **'인기 상품'**, **'판매 수량'** 키워드를 포함해 질문해 주세요!"
        for keywords in answer:
            for keyword in keywords:
                if keyword in question:
                    if keyword in ("총매출","매출"):
                        if total_summary["revenue"] > 0:
                            reply = answer[keywords]
                        else:
                            reply = "매출 데이터가 없습니다."
                    elif keyword in ("인기","가장","상품"):
                        if total_summary['by_product']:
                            reply = answer[keywords]
                        else:
                            reply = "매출 데이터가 없습니다."
                    elif keyword in ("수량","건수"):
                        if total_summary['quantity']:
                            reply = answer[keywords]
                        else:
                            reply = "수량 데이터가 없습니다."                        
                    break
        st.session_state.messages.append({"role": "user", "content": question})
        st.session_state.messages.append({"role": "assistant", "content": reply})

    for message in st.session_state.messages:
        with st.chat_message(message["role"]):
            st.write(message["content"])

#========================================================================================

with tab4:
    if "stock" not in st.session_state:
        st.session_state.stock = []
    if "rental" not in st.session_state:
        st.session_state.rental = []
        
    stock = st.session_state.stock
    rental = st.session_state.rental

    art1, art2 = st.tabs(["물품 관리", "물품 대여"])
    with art1:

        ma1, ma2, ma3 = st.tabs(["물품 추가", "물품 삭제", "물품 수정"])

        with ma1:
            st.subheader("물품추가/조회")

            with st.form("add_form", clear_on_submit=True):
                s_name = st.text_input("상품명 (1~40자)")

                sc1, sc2, sc3 = st.columns(3)
                with sc1:
                    s_id = st.number_input("id", min_value=1, max_value=1000, value=1)
                with sc2:
                    s_qty = st.number_input("수량", min_value=1, max_value=1000, value=1)
                with sc3:
                    s_price = st.number_input("단가", min_value=1000, max_value=10_000_000, value=5000, step=500)

                submitted_add = st.form_submit_button("재고 추가")

            if submitted_add:

                sub_name = s_name.strip()
                if not sub_name or len(sub_name) > 40:
                    st.error("상품명은 공백 제외 1~40글자로 입력하세요.")
                else:
                    id_check = False
                    for item in stock:
                        if item["id"] == s_id:
                            id_check = True
                            break

                    if id_check:
                        st.error("이미 사용 중인 ID입니다.")
                    else:
                        stock.append({"id": int(s_id),"product": sub_name,"quantity": int(s_qty),"price": int(s_price)})
                        st.success(f"{sub_name} 재고 {s_qty}개가 등록되었습니다.")

            st.subheader("현재 재고 목록")
            if stock:
                st.dataframe(stock, use_container_width=True)
            else:
                st.info("등록된 물품이 없습니다.")

        with ma2:
            st.subheader("물품삭제")

            with st.form("del_form", clear_on_submit=True):
                del_id = st.number_input("삭제할 물품 ID", min_value=1, max_value=1000, value=1)
                submitted_del = st.form_submit_button("재고 삭제")
                
            if submitted_del:
                found = False
                for item in stock:
                    if item["id"] == del_id:
                        stock.remove(item)
                        found = True
                        break
                    
                if found:
                    st.success("물품이 삭제되었습니다.")
                    st.dataframe(stock, use_container_width=True)
                else:
                    st.error("물품을 찾을수없습니다.")

        with ma3:
            st.subheader("물품수정")

            with st.form("ret_form", clear_on_submit=True):
                cor_id = st.number_input("수정할 물품 ID", min_value=1, max_value=1000, value=1)
                
                cor_name = st.text_input("수정할 상품명")
                cor_qty = st.number_input("수정할 수량", min_value=1, max_value=1000, value=1)
                cor_price = st.number_input("수정할 단가", min_value=1000, max_value=10_000_000, value=5000, step=500)
                
                submitted_cor = st.form_submit_button("재고 수정")
            
            if submitted_cor:
                found = False
                for item in stock:
                    if item["id"] == cor_id:
                        item["product"] = cor_name.strip()
                        item["quantity"] = int(cor_qty)
                        item["price"] = int(cor_price)
                        
                        found = True
                        break
                
                if found:
                    st.success("물품 정보가 수정되었습니다.")
                    st.dataframe(stock, use_container_width=True)
                else:
                    st.error("물품을 찾을수 없습니다.")

    with art2:

        ret1, ret2, ret3 = st.tabs(["금액안내", "대여/반납", "대여목록"])

        with ret1:
            st.subheader("금액안내")

        with ret2:
            st.subheader("물품대여")
            submitted_rental = False
            
            with st.form("rental_form", clear_on_submit=True):
                r_name = st.text_input("대여자 이름: ")
                
                product_list = []
                
                for item in stock:
                    product_list.append(item["product"])
                    
                if product_list:
                    r_product = st.selectbox("대여 물품", product_list)
                    
                    r_qty = st.number_input("대여 수량", min_value=1, max_value=1000, value=1)
                    submitted_rental = st.form_submit_button("대여 신청")
                else:
                    st.info("등록된 물품이 없습니다.")
                    submitted_rental = False
            
            if submitted_rental:
                r_name = r_name.strip()
                
                if not r_name:
                    st.error("대여자 이름을 입력하세요.")
                    
                else:
                    for item in stock:
                        if item["product"] == r_product:
                            if item["quantity"] >= r_qty:
                                item["quantity"] -= int(r_qty)
                                
                                rental.append({"id": len(rental)+1, "name": r_name, "product": r_product, "quantity": int(r_qty), "status": "대여중"})
                                st.success(f"{r_name}님이 {r_product}{r_qty}개를 대여했습니다.")
                            else:
                                st.error("재고 수량이 부족합니다.")
                            break
        with ret3:
            st.subheader("대여 목록")
            if rental:
                st.dataframe(rental, use_container_width=True)
            else:
                st.info("대여 내역이 없습니다.")
            
            st.divider()
            
            st.subheader("물품 반납")
            with st.form("return_form", clear_on_submit=True):
                return_id = st.number_input("반납할 대여 번호", min_value=1, max_value=1000, value=1)
                submitted_return = st.form_submit_button("반납")
            
            if submitted_return:
                found = False
                
                for rent in rental:
                    if rent["id"] == return_id:
                        found=True
                        if rent["status"] == "대여중":
                            for item in stock:
                                if item["product"] == rent["product"]:
                                    item["quantity"] += rent["quantity"]
                                    rent["status"] = "반납완료"
                                    
                                    st.success(f"{rent['name']}님의 {rent['product']} {rent['quantity']}개가 반납되었습니다.")
                                    break
                        else:
                            st.error("반납된 대여내역 입니다.")
                        break
                
                if not found:
                    st.error("대여번호를 찾을수 없습니다.")
            
            if rental:
                st.dataframe(rental, use_container_width=True)
            else:
                st.info("대여 내역이 없습니다.")
            
    # art1,art2 = st.tabs(["물품 관리","물품 대여"])
    # with art1:
    #     ma1,ma2,ma3= st.tabs(["물품 추가","물품 삭제","물품 수정"])
    #     with ma1:
    #         st.subheader("물품추가/조회")
    #         s_name = st.text_input("상품명 (1~40자)")
                    
    #         with st.form("add_form", clear_on_submit=True):
    #             sc1, sc2, sc3= st.columns(3)
    #             with sc1:
    #                 s_id = sc1.number_input("id",min_value=1, max_value=1000, value=1)
    #             with sc2:
    #                 s_qty = sc2.number_input("수량", min_value=1, max_value=1000, value=1)
    #             with sc3:
    #                 s_price = sc3.number_input("단가", min_value=1000, max_value=10_000_000, value=5000, step=500)
    #             submitted_add = st.form_submit_button("재고 추가")


    #         if submitted_add:
    #             sub_name = s_name.strip()
    #             if not sub_name or len(sub_name) > 40:
    #                 st.error("상품명은 공백 제외 1~40글자로 입력하세요.")
    #             else:
    #                 posorder.append({"id": int(s_id), "product": sub_name, "quantity": int(s_qty), "price":int(s_price)})
    #                 st.success(f"{sub_name ,s_id} {s_qty}개 (총{s_qty * s_price:,}원) 주문이 등록되었습니다! 대시보드 탭에서 확인하세요.")

    #     with ma2:
    #         st.subheader("물품삭제")
    #         with st.form("del_form", clear_on_submit=True):
    #             submitted_del = st.form_submit_button("재고 삭제")

    #     with ma3:
    #         st.subheader("물품수정")
    #         with st.form("ret_form", clear_on_submit=True):
    #             submitted_cor = st.form_submit_button("재고 수정")

    # with art2:
    #     ret1,ret2 = st.tabs(["금액안내","대여/반납"])
    #     with ret1:
    #         st.subheader("금액안내")
    #     with ret2:
    #         st.subheader("대여/반납")