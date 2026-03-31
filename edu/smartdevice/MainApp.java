package edu.smartdevice;

public class MainApp {
    public static void main(String[] args) {
        SmartWatch watch = new SmartWatch();

        watch.chargeBattery(45);
        watch.connectWifi("Home_Network_5G");

        System.out.println("Battery Level: " + watch.getBatteryLevel() + "%");
        System.out.println("Wifi Connected: " + watch.isConnected() + " | SSID: " + watch.getSsid());
    }
}