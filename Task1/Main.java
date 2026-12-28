package Task1;

import java.util.Scanner;

public class Main {
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {

        evenOrOdd();
    }

    public static void echo() {
        String echo = scanner.nextLine();
        if (echo.equals("BIGASS")) {
            System.out.println("BIGASS Accepted");
        } else if (echo.equals("Usagi")) {
            System.out.println("Chiikawa");
        } else {
            System.out.println("BEER");
        }

    } 

public static void evenOrOdd(){
   int number = scanner.nextInt();
   if(number < 0)
   if(number % 2 == 1 ) {
    System.out.println("number is odd");
    } else { 
        System.out.println("number is even");
    }
    
} 
} 

