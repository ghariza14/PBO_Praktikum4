/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package praktikum4;

/**
 *
 * @author GHARIZA
 */
import java.util.*;

public class MainKaliBagi {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Masukkan a1: ");
            double a1 = sc.nextDouble();

            System.out.print("Masukkan a2: ");
            double a2 = sc.nextDouble();

            KaliBagi kb = new KaliBagi(a1, a2);

            System.out.println(a1+" x "+a2+" = "+kb.kali());

            try {
                System.out.println(a1+" / "+a2+" = "+kb.bagi());
            } catch (ArithmeticException e) {
                System.out.println("Error : "+e.getMessage());
            }

        } catch (InputMismatchException e) {
            System.out.println("Error : Inputan harus angka!!");
        }
    }
}