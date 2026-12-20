package com.example.book;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

public class BookRepository {
    /* public static List<Book> books = new ArrayList<>(List.of(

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
    } */
    
    private BookRepository(){}

    private static Book makeBook(ResultSet rs) throws SQLException {

        Book book = new Book();

        book.setBookid(rs.getInt("BOOK_ID"));
        book.setTitle(rs.getString("TITLE"));
        book.setAuthor(rs.getString("AUTHOR"));
        book.setPublisher(rs.getString("PUBLISHER"));
        book.setPrice(rs.getInt("PRICE"));
        book.setDescription(rs.getString("DESCRIPTION"));
        book.setNotice(rs.getInt("NOTICE") == 1);

        Timestamp date = rs.getTimestamp("CREATED_AT");

        if (date != null) {
            book.setCreatedAt(date.toLocalDateTime());
        }

        String original = rs.getString("ORIGIN_FILENAME");
        String saved = rs.getString("SAVED_FILENAME");

        book.setOrigin_filename(original);
        book.setSaved_filename(saved);

        if (saved != null) {
            book.setUploadedFile(
                new UploadedFile(saved, original, book.getTitle(), 0)
            );
        }

        return book;
    }

    // 전체 조회 및 검색
    public static List<Book> findAll(String keyword) {

        List<Book> books = new ArrayList<>();

        String sql = "SELECT * FROM BOOK";

        if (keyword != null && !keyword.isBlank()) {
            sql += " WHERE TITLE LIKE ?";
        }

        sql += " ORDER BY BOOK_ID DESC";

        try (
            Connection conn = DBUtil.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)
        ) {

            if (keyword != null && !keyword.isBlank()) {
                pstmt.setString(1, "%" + keyword + "%");
            }

            ResultSet rs = pstmt.executeQuery();

            while (rs.next()) {
                books.add(makeBook(rs));
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return books;
    }

    // 단일 조회
    public static Book findById(int bookid) {

        String sql = "SELECT * FROM BOOK WHERE BOOK_ID = ?";

        try (
            Connection conn = DBUtil.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)
        ) {

            pstmt.setInt(1, bookid);

            ResultSet rs = pstmt.executeQuery();

            if (rs.next()) {
                return makeBook(rs);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }

        return null;
    }

    // 도서 등록
    public static void add(Book book) {

        String sql =
            "INSERT INTO BOOK (BOOK_ID, TITLE, AUTHOR, PRICE, " +
            "PUBLISHER, DESCRIPTION, ORIGIN_FILENAME, " +
            "SAVED_FILENAME, NOTICE, CREATED_AT) " +
            "VALUES (BOOK_SEQ.NEXTVAL, ?, ?, ?, ?, ?, ?, ?, ?, SYSDATE)";

        try (
            Connection conn = DBUtil.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)
        ) {

            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getPrice());
            pstmt.setString(4, book.getPublisher());
            pstmt.setString(5, book.getDescription());
            UploadedFile file = book.getUploadedFile();
            pstmt.setString(6, file.getOriginalName());
            pstmt.setString(7, file.getStoredName());
            pstmt.setInt(8, book.isNotice() ? 1 : 0);

            pstmt.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
