package com.example.book;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
// import java.util.List;
import java.util.Scanner;

public class Admin {
    Connection conn = null;
    Scanner sc = new Scanner(System.in,"MS949");

    Book[] books = new Book[100];
    int count = 0;
    int sct;

    public Admin(){
        try{
            Class.forName("oracle.jdbc.OracleDriver");

            conn = DriverManager.getConnection(
                "jdbc:oracle:thin:@//localhost:1521/XE",
                "system",
                "1234"
            );
            System.out.println("연결 성공");

        } catch (ClassNotFoundException e){
            e.printStackTrace();
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void bookcreate(Book book){
        String sql = "INSERT INTO BOOK(book_id, title, author, price, " +
        "publisher, description, origin_filename, saved_filename, notice, created_at " +
        "VALUES(BOOK_SEQ.NEXTVAL, ?, ?, ?, ?, ?, ?, ?, ?, SYSDATE)";

        try(
            Connection conn = DBUtil.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)
        ){
            pstmt.setString(1, book.getTitle());
            pstmt.setString(2, book.getAuthor());
            pstmt.setInt(3, book.getPrice());
            pstmt.setString(4, book.getPublisher());
            pstmt.setString(5, book.getDescription());
            pstmt.setString(6, book.getOrigin_filename());
            pstmt.setString(7, book.getSaved_filename());
            pstmt.setInt(8, book.isNotice() ? 1 : 0);

            pstmt.executeUpdate();
            pstmt.close();
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public static Book findById(int bookid){
        String sql = "SELECT * FROM BOOK WHERE book_id = ?";

        try(
            Connection conn = DBUtil.getConnection();
            PreparedStatement pstmt = conn.prepareStatement(sql)
        ){
        
        
        } catch(SQLException e){
            e.printStackTrace();
        }
        return null;
    }



    public void bookdelete(Book book) {
        try {
            String sql = "DELETE FROM book " + "WHERE bid = ? ";

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1,sct);

            int rows = pstmt.executeUpdate();
            System.out.println("삭제된 행 수: "+rows);

            System.out.println("정상적으로 삭제 되었습니다.");
            pstmt.close();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    public void bookselect(Book book) {
        try{
            String sql = "" +
            "SELECT book_id,title,author,publisher,price,description,origin_filename,saved_filename,created_at "+
            "FROM book "+
            "WHERE book_id=?";

            System.out.println();
            System.out.println("검색할 id");
            sct = Integer.parseInt(sc.nextLine());

            PreparedStatement pstmt = conn.prepareStatement(sql);
            pstmt.setInt(1,sct);

            ResultSet rs = pstmt.executeQuery();

            System.out.println("데이터 베이스 출력부");
            if(rs.next()){
                Book books = new Book();
                books.setBookid(rs.getInt("bookid"));
                books.setTitle(rs.getString("title"));
                books.setAuthor(rs.getString("author"));
                books.setPublisher(rs.getString("publisher"));
                books.setPrice(rs.getInt("price"));
                books.setDescription(rs.getString("description"));
                books.setOrigin_filename(rs.getString("origin_filename"));
                books.setSaved_filename(rs.getString("saved_filename"));
                System.out.println(books.toString());
            } else {
                System.out.println("사용자 id 존재하지 않음");
            }
            System.out.println();
            rs.close();
            pstmt.close();

            if(count == 0){
                System.out.println("등록된 도서가 없음");
            } else {
                for(int i=0;i<count;i++){
                    System.out.println(books[i].toString());
                }
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    public void dbclose(){
        try{
            if(conn != null){
                try{
                    conn.close();
                    System.out.println("연결끊기");
                } catch (SQLException e) {
                }
            }
        } catch (Exception e){
            e.printStackTrace();
        }
    }
}
