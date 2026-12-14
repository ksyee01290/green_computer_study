package com.example.book;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {
    public static List<Book> books = new ArrayList<>(List.of(

        new Book(1, "노인 과 바다", "정근원", "근코퍼레이션", 250000, "노인은 바다를 건넌다\n 하지만 바다에 빠져버린다.", "근원과 바다","노인과 바다",true, LocalDateTime.of(2026, 11, 2, 9, 0)),
        new Book(2, "개미", "노스트라다무스", "근코퍼레이션", 820000, "개미는 오늘도 열심히 일을 하네", "배짱이","개미",false, LocalDateTime.of(2026, 11, 20, 14, 30)),
        new Book(3, "나무", "노스트라다무스", "근코퍼레이션", 150000, "세계수는 행성을 지탱한다 ", "세계수","나무",false, LocalDateTime.of(2026, 11, 21, 10, 5)),
        new Book(4, "자비와 인내", "곽철용", "근코퍼레이션", 25000, "철용이는 자비를 배푼다 괴로울지라도", "주먹과 고통","자비와 인내",false, LocalDateTime.of(2026, 11, 22, 18, 45)),
        new Book(5, "종말론", "노스트라다무스", "근코퍼레이션", 1800000, "종말이 오기까지 불과 300일 마지막을 장식하자", "좀비 종말에 가까워지다","종말론",false, LocalDateTime.of(2026, 11, 25, 8, 15))
    ));
    public static int nextBookId = 6;

    private BookRepository(){}

    public static List<Book> findAll(String keyword){
        List<Book> result = new ArrayList<>();
        for (Book p : books){
            if(keyword == null || keyword.isBlank() || p.getTitle().contains(keyword)){
                result.add(p);
            }
        }
        return result;
    }

    public static Book findById(int bookid){
        for(Book p : books){
            if(p.getBookid() == bookid){
                return p;
            }
        }
        return null;
    }
}
