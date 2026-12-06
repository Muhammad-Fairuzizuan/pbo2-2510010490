package id.ac.uniska.pbo2.p11;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/** Operasi CRUD tabel anggota denggan PreparedStatement dan try-with-resources. */
public class CrudAnggotaKonsol {

    public static void main(String[] args) throws SQLException {
        tampilkanSemua();

        String npmUji = "2410099999";
        int id = tambah(npmUji, "Andi Wijaya", "Teknik Informatika", "andi@contoh.com");
        System.out.println("\nAnggota baru disimpan dengan id " + id);

        cariNama("Andi");
        ubahEmail(npmUji, "andi.wijaya@uniska-bjm.ac.id");

        hapusNpm(npmUji);
        tampilkanSemua();

        // Ditolak MySQL karna constraint FOREIGN KEY (fk_peminjaman_anggota) pada tabel peminjaman.
        // hapusNpm("2410010001");
    }

    /** CREATE: menyimpan anggota baru dan mengembalikan id yang dibuat MySQL. */
    static int tambah(String npm, String nama, String prodi, String email) throws SQLException {
        String sql = "INSERT INTO anggota (npm, nama, prodi, email) VALUES (?, ?, ?, ?)";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql,
                        Statement.RETURN_GENERATED_KEYS)) {
            ps.setString(1, npm);
            ps.setString(2, nama);
            ps.setString(3, prodi);
            ps.setString(4, email);
            ps.executeUpdate();

            try (ResultSet kunci = ps.getGeneratedKeys()) {
                if (kunci.next()) {
                    return kunci.getInt(1);
                }
                throw new SQLException("Gagal mengambil ID anggota yang dihasilkan MySQL.");
            }
        }
    }

    /** READ: menampilkan npm, nama, dan prodi semua anggota diurutkan berdasarkan npm. */
    static void tampilkanSemua() throws SQLException {
        String sql = "SELECT npm, nama, prodi FROM anggota ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql);
                ResultSet rs = ps.executeQuery()) {
            System.out.println("\nDaftar anggota:");
            while (rs.next()) {
                System.out.printf("%-12s %-20s %s%n",
                        rs.getString("npm"),
                        rs.getString("nama"),
                        rs.getString("prodi"));
            }
        }
    }

    /** READ dengan parameter: mencari anggta yang kolom namanya mengandug kata tertentu. */
    static void cariNama(String kata) throws SQLException {
        String sql = "SELECT npm, nama, prodi, email FROM anggota WHERE nama LIKE ? ORDER BY npm";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, "%" + kata + "%");
            try (ResultSet rs = ps.executeQuery()) {
                System.out.println("\nHasil pencarian nama \"" + kata + "\":");
                while (rs.next()) {
                    String email = rs.getString("email");
                    System.out.printf("  %-12s %-20s %-20s %s%n",
                            rs.getString("npm"),
                            rs.getString("nama"),
                            rs.getString("prodi"),
                            email != null ? email : "-");
                }
            }
        }
    }

    /** UPDATE: memperrbarui email anggota berdasarkan npm dan mencetak jumlah baris terpengaruh. */
    static void ubahEmail(String npm, String emailBaru) throws SQLException {
        String sql = "UPDATE anggota SET email = ? WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, emailBaru);
            ps.setString(2, npm);
            int baris = ps.executeUpdate();
            System.out.println("\nEmail diubah untuk NPM " + npm + ", baris terpengaruh: " + baris);
        }
    }

    /** DELETE: menghapuss anggota berdasarkan npm dan mencetak jumlah baris terpengaruh. */
    static void hapusNpm(String npm) throws SQLException {
        String sql = "DELETE FROM anggota WHERE npm = ?";
        try (Connection conn = KoneksiDatabase.buka();
                PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, npm);
            int baris = ps.executeUpdate();
            System.out.println("\nAnggota NPM " + npm + " dihapus, baris terpengaruh: " + baris);
        }
    }
}
