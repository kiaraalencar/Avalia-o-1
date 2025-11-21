import java.util.Scanner;
public class Main {
      public static void main (String[] args) {
          Scanner input = new Scanner(System.in) ;
 System.out.print("informar a temperatura de grau °C") ;
  int celsius = input.nextInt();
    double Fahrenheit = (celsius * 9/5 ) + 32 ;
     double Kevin = celsius + 273.15 ;

      System.out.println ("  temperatura  grau celsius é : " + celsius );
      
     System.out.println( " temperatura grau Fahrenheit é : " + Fahrenheit ); 
     
     System.out.println ( " temperatura grau Kevin : "  + Kevin );
      }
}