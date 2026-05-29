/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package koneksidatabase;
import java.sql.*;
/**
 *
 * @author cello
 */
public class ValidasiKoneksi {
    public static boolean cekKoneksi() {
Connection conn = Koneksi.getConnection();
if (conn != null) {
System.out.println("Validasi berhasil! Database terhubung.");
return true;
} else {
System.out.println("Validasi gagal! Database tidak terhubung.");
return false;
}
}
}
