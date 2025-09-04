/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package guessthenmber;
import java.util.Scanner;

/**
 *
 * @author RC_Student_lab
 */
public class GuessTheNmber {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        int numberForGuessing = 9;
        Scanner scanner = new Scanner(System.in);
        
        
       while (true){
           System.out.println("Guess a number (between 1 to 10)");
           int guess = scanner.nextInt();
           
           if (guess==numberForGuessing){
                System.out.println("Congradulations! You guessed it!");
                break;
           }else{
               System.out.println("Try again!");
           }
       }
        
    }
    
}
