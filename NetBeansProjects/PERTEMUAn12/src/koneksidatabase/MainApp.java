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
    public class MainApp {
        public static void main(String[] args) throws SQLException {
    // Cek koneksi dulu
    if (!ValidasiKoneksi.cekKoneksi()) {
    System.out.println("Program dihentikan.");
    return;
    }
    Connection conn = Koneksi.getConnection();
    Statement st = conn.createStatement();
    // Tampilkan semua data mahasiswa
    System.out.println("\n===== DATA MAHASISWA =====");
    ResultSet rs = st.executeQuery("SELECT * FROM mahasiswa");
    while (rs.next()) {
    System.out.println(
    "ID: " + rs.getInt("id") +
    " | NIM: " + rs.getString("nim") +
    " | Nama: " + rs.getString("nama") +
    " | Jurusan: " + rs.getString("jurusan")
    );
    }
    // Tambah data baru
    System.out.println("\n===== TAMBAH DATA =====");
    st.executeUpdate("INSERT INTO mahasiswa (nim, nama, jurusan) " +
    "VALUES ('004', 'Dewi Lestari', 'Teknik Elektro')");
    System.out.println("Data berhasil ditambahkan!");
    // Tampilkan ulang setelah insert
    System.out.println("\n===== DATA SETELAH DITAMBAH =====");
    rs = st.executeQuery("SELECT * FROM mahasiswa");
    while (rs.next()) {
    System.out.println(
    "ID: " + rs.getInt("id") +
    " | NIM: " + rs.getString("nim") +
    " | Nama: " + rs.getString("nama") +
            " | Jurusan: " + rs.getString("jurusan")
    );
    }
    conn.close();
    }

    }
        