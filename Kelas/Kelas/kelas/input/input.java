package kelas.input;

import java.util.Scanner;
public class input {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        System.out.println("Masukkan nama : ");
        String a = input.nextLine();
        System.out.println("angka pertama : " + a);
    }
}