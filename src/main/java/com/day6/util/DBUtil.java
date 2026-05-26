package com.day6.util;

import java.sql.Connection;
import java.sql.DriverManager;

public class DBUtil {
    private static final String URL = "jdbc:postgresql://localhost:5432/bugtracker";
    private static final String USER = "postgres";
    private static final String PASSWORD = "Sriswathi*2005";
    public static Connection getConnection(){
        try{
            return DriverManager.getConnection(URL,USER,PASSWORD);
        }
        catch(Exception e){
            throw new RuntimeException(e);

        }
        //return null;
    }
}
