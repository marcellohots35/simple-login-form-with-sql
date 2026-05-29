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
public class TampilNilai {
    public static void main(String[] args) throws SQLException {
// Cek koneksi dulu
if (!ValidasiKoneksi.cekKoneksi()) {
System.out.println("Program dihentikan.");
return;
}
Connection conn = Koneksi.getConnection();
Statement st = conn.createStatement();

// Tampilkan semua data nilai
System.out.println("\n===== DATA NILAI MAHASISWA =====");
ResultSet rs = st.executeQuery("SELECT * FROM nilai");
while (rs.next()) {
    System.out.println(
"ID: " + rs.getInt("id") +
" | NIM: " + rs.getString("nim") +
" | Matkul: " + rs.getString("mata_kuliah") +
" | Nilai: " + rs.getInt("nilai")
);
}
conn.close();
}
}

