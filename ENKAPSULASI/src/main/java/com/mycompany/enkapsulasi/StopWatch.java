package com.mycompany.enkapsulasi;

public class StopWatch {

    // atribut (enkapsulasi) variabel dalam class 
    private long startTime; //mulai
    private long endTime;//waktu selesai

    // konstruktor tanpa parameter
    public StopWatch() {
        startTime = System.currentTimeMillis(); //mengambil waktu sekarang (dalam ms)
    }

    // method start
    public void start() {
        startTime = System.currentTimeMillis();// untuk memulai waktu ulang digunakan sebelum proses
    }

    // method stop
    public void stop() {
        endTime = System.currentTimeMillis(); //menghentkn waktu
    }

    // method get elapsed time/ menghitung selisih waktu
    public long getElapsedTime() {
        return endTime - startTime;
    }
}