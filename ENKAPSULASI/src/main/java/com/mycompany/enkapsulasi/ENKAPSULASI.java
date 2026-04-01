package com.mycompany.enkapsulasi;

import java.util.Random;

public class ENKAPSULASI {

    public static void main(String[] args) {

        int n = 100000; //menentukan jumlah data 
        int[] data = new int[n];
        Random rand = new Random();

        // isi array dengan angka random
        for (int i = 0; i < n; i++) {
            data[i] = rand.nextInt(100000);
        }

        // buat objek stopwatch
        StopWatch sw = new StopWatch();

        // mulai hitung waktu
        sw.start();

        // sorting
        selectionSort(data);

        // stop waktu
        sw.stop();

        // output
        System.out.println("Waktu eksekusi: " 
                + sw.getElapsedTime() + " milidetik");
    }

    // method selection sort
    public static void selectionSort(int[] arr) {
        int n = arr.length; //menyimpan panjang array

        for (int i = 0; i < n - 1; i++) { // loop utama (menentukan posisi)
            int minIndex = i;

            for (int j = i + 1; j < n; j++) {
                if (arr[j] < arr[minIndex]) {
                    minIndex = j;
                }
            }

            // tukar data
            int temp = arr[i]; // nilai kecil ke depan-
            arr[i] = arr[minIndex]; // nilai lama di pindahkan
            arr[minIndex] = temp;
        }
    }
}