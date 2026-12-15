package com.example.book;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Scanner;

public class Admin implements AdminManageable{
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

    @Override
    public void bookcreate(Book book) {
        try{
            if(count<books.length){
                String sql = ""+ "INSERT INTO book(book_id, title, author, publisher, price, description, origin_filename, saved_filename) " + "VALUES(?,?,?,?,?,?,?,?)";
                PreparedStatement pstmt = conn.prepareStatement(sql);

                for(int i=0;i<count;i++){
                    pstmt.setInt(1,books[i].getBookid());
                    pstmt.setString(2,books[i].getTitle());
                    pstmt.setString(3,books[i].getAuthor());
                    pstmt.setString(4,books[i].getPublisher());
                    pstmt.setInt(5,books[i].getPrice());
                    pstmt.setString(6,books[i].getDescription());
                    pstmt.setString(7,books[i].getOrigin_filename());
                    pstmt.setString(8,books[i].getSaved_filename());
                }
                int rows = pstmt.executeUpdate();
                System.out.println("저장된 행 수: "+ rows);

                pstmt.close();
                System.out.println("결과: 성공적으로 등록");

                books[count] = book;
                count++;
            }
        } catch (SQLException e){
            e.printStackTrace();
        }
    }

    @Override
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

    @Override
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

    @Override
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
