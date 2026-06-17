package com.example.formulariodeber;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class Conexion {

    public static Connection getConexion() throws SQLException{
        String url = "jdbc:postgresql://localhost:5432/Tienda";
        String user = "postgres";
        String pass = "Pocoyoxd2003";
        return DriverManager.getConnection(url, user, pass);
    }


}
