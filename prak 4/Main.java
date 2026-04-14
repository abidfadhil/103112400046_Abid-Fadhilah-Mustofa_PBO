public class Main {
    public static void main(String[] args) {
        // Membuat objek Fakultas
        Fakultas fkt = new Fakultas("Informatika");
        
        // Menambah Prodi (Komposisi)
        fkt.tambahProdi("S1 Software Engineering");
        fkt.tambahProdi("S1 Data Science");

        // Membuat objek Dosen (Bisa berdiri sendiri)
        Dosen dosen1 = new Dosen("Pak Eko");
        Dosen dosen2 = new Dosen("Bu Retno");

        // Menghubungkan Dosen ke Prodi (Agregasi)
        Prodi se = fkt.getDaftarProdi().get(0);
        se.tambahDosen(dosen1);
        se.tambahDosen(dosen2);

        // Output hasil
        System.out.println("=== Data Kampus ===");
        fkt.tampilkanFakultas();
        System.out.println("-------------------");
        se.tampilkanInfo();
        System.out.println("-------------------");
        dosen1.mengajar();
    }
}