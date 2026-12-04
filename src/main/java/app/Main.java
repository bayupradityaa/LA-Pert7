package app;
import model.Mahasiswa;
import model.MahasiswaAktif;

public class Main {
    public static void main(String[] args) {
        
        Mahasiswa mhs = new MahasiswaAktif(
        "Bayu Praditya",
        "50423264"
        );
        
        System.out.println("====Data Mahasiswa===");
        System.out.println("Nama : " + mhs.getNama());
        System.out.println("NPM : " + mhs.getNpm());
    }
}

