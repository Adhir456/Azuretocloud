/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.dowhilemenu;
import java.util.Scanner;

/**
 *
 * @author admin
 */
public class DoWhileMenu {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int choice;
        do{
            System.out.println("\n Menu");
            System.out.println("1. Option 1");
            System.out.println("2. Option 2");
            System.out.println("Enter your Choice");
            choice = scanner.nextInt();
            
            switch (choice){
                case 1:
                    System.out.println("You selected option 1");
                    break;
                case 2:    
                System.out.println("You selected option 2");
                break;
                
                case 3:
                System.out.print("Exiting...");
                break;
                
                default:
                    System.out.println("Invaild choice. Try again");
                    break;
                    
                
                
                
                
                
                
                
                
            }
        }while (choice !=3);
        
        
    }
}
