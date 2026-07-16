package dev.umar.connections;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    private static final String url =
            "jdbc:mysql://localhost:3306/library_management";
    private static final String user = "root";
    private static final String password = "Umar@9989";
    public static Connection getConnection(){
        try{
            return DriverManager.getConnection(url , user , password);
        }catch (SQLException e){
            e.printStackTrace();
        }
        return null;
    }
}

