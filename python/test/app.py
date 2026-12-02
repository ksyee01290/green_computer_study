import json

a={"book","pen","note","com"}
b={"pen","bag","com"}

items = [("book",1000),("note",11000),("pen",3000),("back",8000),("ssd",5000),("com",0)]

#3-1번
st = sorted(items, key=lambda item: item[1], reverse=True)
print("최고가상품: ",st[0])
print("최저가상품: ",st[-1])
print("추천 top3: ",st[:3])

#3-2번
nam1 = {"name":"교집합","mes":sorted(a & b)}
nam2 = {"name":"차집합","mes":sorted(a - b)}
nam3 = {"name":"합집합","mes":sorted(a | b)}
print(nam1)
print(nam2)
print(nam3)
#set() 으로 빈 집합을 만들어야 하는 이유는 같은 부류에 중복이 있으면 안되기 때문이다

#3-3번
dick = {"oder": items, "oder": 120000}
values = [23,31,0]
totals = [n for n in values if n>0]
report = {str(i+1): v for i, v in enumerate(totals)}

print(totals)
print(report)

text = json.dumps(report, ensure_ascii=False)
print(text)
print("주문내역: ", json.loads(text)["2"])