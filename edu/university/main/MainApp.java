package edu.university.main;

import edu.university.model.Mahasiswa;

public class MainApp {
    public static void main(String[] args) {
        Mahasiswa[] mhs = {
                new Mahasiswa("101", "Andi", 3.8),
                new Mahasiswa("102", "Budi", 3.2),
                new Mahasiswa("103", "Citra", 2.1)
        };

        for (Mahasiswa m : mhs) {
            System.out.println(m.getNim() + " | " + m.getNama() + " | " + m.getIpk() + " | " + m.getKategoriIPK());
        }
    }
}