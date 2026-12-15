package com.example.book;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;

import javax.management.relation.Role;

public class RoleDao {
    private static String dburl = "jdbc:oracle:thin:@//localhost:1521/XE";
    private static String dbUser = "system";
    private static String dbpasswd = "1234";

    public Role getRole(Integer role_id){
        Role role = null;
        Connection conn = null;
        PreparedStatement ps = null;
        ResultSet rs = null;
        
        try{
            Class.forName("com.oracle.jdbc.Driver");
            conn = DriverManager.getConnection(dburl, dbUser, dbpasswd);
            
        } catch (Exception e){

        }
    }
}
