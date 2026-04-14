import java.util.ArrayList;

public class Fakultas {
    private String namaFakultas;
    private ArrayList<Prodi> daftarProdi;

    public Fakultas(String namaFakultas) {
        this.namaFakultas = namaFakultas;
        this.daftarProdi = new ArrayList<>();
    }

    public void tambahProdi(String namaProdi) {
        // Implementasi Komposisi: Objek Prodi dibuat di dalam Fakultas
        Prodi prodiBaru = new Prodi(namaProdi);
        daftarProdi.add(prodiBaru);
    }

    public ArrayList<Prodi> getDaftarProdi() {
        return daftarProdi;
    }

    public void tampilkanFakultas() {
        System.out.println("Fakultas: " + namaFakultas);
        for (Prodi p : daftarProdi) {
            System.out.println("> " + p.getNamaProdi());
        }
    }
}