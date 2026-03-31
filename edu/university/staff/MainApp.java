package edu.university.staff;

public class MainApp {
    public static void main(String[] args) {
        Pegawai[] pegawais = {
                new Dosen("Dr. Surya", 5000000, 12),
                new StafAdministrasi("Rina", 3500000, 15)
        };

        for (Pegawai p : pegawais) {
            System.out.println(p.getNama() + " - Rp" + p.hitungGaji());
        }
    }
}