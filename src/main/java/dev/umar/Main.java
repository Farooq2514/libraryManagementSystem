package dev.umar;

import dev.umar.connections.DBConnection;
import dev.umar.menu.MainMenu;

import java.sql.Connection;

public class Main {
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        if(conn == null){
            System.out.println("Connection is null");
            return ;
        }
        MainMenu mainMenu = new MainMenu(conn);
        mainMenu.start();
    }
}
