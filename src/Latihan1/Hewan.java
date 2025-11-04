// Abstract class Hewan
public abstract class Hewan {
    protected String nama;

    public Hewan(String nama) {
        this.nama = nama;
    }

    // Abstract method - harus diimplementasikan oleh subclass
    public abstract void bersuara();

    // Concrete method - sudah punya implementasi
    public void makan() {
        System.out.println(nama + " sedang makan");
    }

    public void tidur() {
        System.out.println(nama + " sedang tidur");
    }

    public void tampilkanInfo() {
        System.out.println("Nama: " + nama);
    }
}
