/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package sstm_biaya_persalinan;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
/**
 *
 * @author ALLIFIYAA
 */
public class Koneksi {
    private static Connection mysqlkoneksi;
    
    public static Connection configDB() throws SQLException {
        try {
            // Ubah 'db_persalinan' sesuai nama database yang Anda buat di phpMyAdmin
            String url = "jdbc:mysql://localhost:3306/db_persalinan"; 
            String user = "root";
            String pass = "";
            DriverManager.registerDriver(new com.mysql.cj.jdbc.Driver());
            mysqlkoneksi = DriverManager.getConnection(url, user, pass);
        } catch (Exception e) {
            System.err.println("Koneksi gagal " + e.getMessage()); 
        }
        return mysqlkoneksi;
    }
}

