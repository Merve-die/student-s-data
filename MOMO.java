/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.momo;

/**
 *
 * @author GRACE
 */
import java.util.Scanner;
public class MOMO {

    public static void main(String[] args) {
        Scanner save =new Scanner (System.in);
        System.out.println("================\nWELCOME TOMMOBILEMMONEY\n============") ;
        System.out.println("Select your option \n 1. Send Money. \n2 . Withdraw Money. \n3. Check balance");
        int opt= save.nextInt();
        switch(opt){
            case 1 :
                System.out.println("Send Money Section");
                break;
            case 2 :
                System.out.println("Withdraw cash Selection");
                break;
            case 3 :
                System.out.println("Check balance Selection");
                break;
            default:
                System.out.println("Entered wrong option");
                break;
        }
    }
}
