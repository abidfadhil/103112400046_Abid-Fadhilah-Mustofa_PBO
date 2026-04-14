import java.util.ArrayList;

public class Prodi {
    private String namaProdi;
    private ArrayList<Dosen> daftarDosen;

    public Prodi(String namaProdi) {
        this.namaProdi = namaProdi;
        this.daftarDosen = new ArrayList<>();
    }

    public String getNamaProdi() {
        return namaProdi;
    }

    public void tambahDosen(Dosen dosen) {
        daftarDosen.add(dosen);
    }

    public void tampilkanInfo() {
        System.out.println("Prodi: " + namaProdi);
        for (Dosen d : daftarDosen) {
            System.out.println("- " + d.getNama());
        }
    }
}