public class Dosen {
    private String nama;

    public Dosen(String nama) {
        this.nama = nama;
    }

    public String getNama() {
        return nama;
    }

    public void mengajar() {
        System.out.println("Dosen " + nama + " sedang mengajar mata kuliah.");
    }
}