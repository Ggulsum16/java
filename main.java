/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package javaapplication56;

import java.util.Scanner;
import java.util.Random;

public class JavaApplication56 {


    public static void main(String[] args) {
       

        Scanner oku = new Scanner(System.in);
        Random rnd = new Random();

        int secim = 0;

        String[] takimlar = new String[4];
        int[][][] skorlar = new int[6][2][2];

        boolean takimGirildi = false;
        boolean fiksturOlustu = false;
        boolean skorAtandi = false;

       
        int[][] ev = {
            {0, 2}, {1, 3},
            {0, 1}, {2, 3},
            {0, 3}, {1, 2}
        };

        int[][] dep = {
            {1, 3}, {0, 2},
            {2, 0}, {1, 3},
            {1, 0}, {3, 2}
        };

        while (secim != 5) {

            System.out.println("\n1- Takım İsimlerini Belirle");
            System.out.println("2- Fikstür Oluştur");
            System.out.println("3- Skorları Rastgele Ata");
            System.out.println("4- Puan Durumuna Göz At");
            System.out.println("5- Çıkış");
            System.out.print("Seçiminiz: ");

            secim = oku.nextInt();

            switch (secim) {

                case 1:
                    oku.nextLine();
                    for (int i = 0; i < 4; i++) {
                        System.out.print((i + 1) + ". takım adı: ");
                        takimlar[i] = oku.nextLine();
                    }
                    takimGirildi = true;
                    break;

                case 2:
                    if (!takimGirildi) {
                        System.out.println("Önce takım isimlerini giriniz!");
                        break;
                    }

                    System.out.println("\n--- FİKSTÜR ---");
                    for (int h = 0; h < 6; h++) {
                        System.out.println((h + 1) + ". Hafta");
                        System.out.println(takimlar[ev[h][0]] + " - " + takimlar[dep[h][0]]);
                        System.out.println(takimlar[ev[h][1]] + " - " + takimlar[dep[h][1]]);
                        System.out.println();
                    }

                    fiksturOlustu = true;
                    break;

                case 3:
                    if (!fiksturOlustu) {
                        System.out.println("Önce fikstür oluşturmalısınız!");
                        break;
                    }

                    if (skorAtandi) {
                        System.out.println("Skorlar zaten atanmış.");
                        break;
                    }

                    System.out.println("\n--- SKORLAR ---");
                    for (int h = 0; h < 6; h++) {
                        System.out.println((h + 1) + ". Hafta");
                        for (int m = 0; m < 2; m++) {
                            skorlar[h][m][0] = rnd.nextInt(6);
                            skorlar[h][m][1] = rnd.nextInt(6);

                            System.out.println(
                                takimlar[ev[h][m]] + " " + skorlar[h][m][0] + " - " +skorlar[h][m][1] + " " +takimlar[dep[h][m]]
                            );
                        }
                        System.out.println();
                    }

                    skorAtandi = true;
                    break;

                case 4:
                    if (!skorAtandi) {
                        System.out.println("Önce skorları atamalısınız!");
                        break;
                    }

                    int[] puan = new int[4];

                    for (int h = 0; h < 6; h++) {
                        for (int m = 0; m < 2; m++) {

                            int evT = ev[h][m];
                            int depT = dep[h][m];

                            int evGol = skorlar[h][m][0];
                            int depGol = skorlar[h][m][1];

                            if (evGol > depGol) {
                                puan[evT] += 3;
                            } else if (depGol > evGol) {
                                puan[depT] += 3;
                            } else {
                                puan[evT] += 1;
                                puan[depT] += 1;
                            }
                        }
                    }

                    System.out.println("\n--- PUAN DURUMU ---");
                    for (int i = 0; i < 4; i++) {
                        System.out.println(takimlar[i] + " : " + puan[i] + " puan");
                    }
                    break;

                case 5:
                    System.out.println("Programdan çıkılıyor...");
                    break;

                default:
                    System.out.println("Geçersiz seçim!");
    }
        }
    }}

