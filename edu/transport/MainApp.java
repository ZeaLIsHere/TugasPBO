package edu.transport;

public class MainApp {
    public static void main(String[] args) {
        Kendaraan mobil = new Mobil("Avanza", 150);
        Kendaraan motor = new Motor("Vario", 100);

        System.out.println(mobil.getNama() + " - Waktu: " + mobil.hitungWaktuTempuh(120) + " jam");
        System.out.println(motor.getNama() + " - Waktu: " + motor.hitungWaktuTempuh(120) + " jam");
    }
}