 import java.util.Scanner;
public class Main {
  public static void main(String[] args) {
   Scanner scanner = new Scanner(System.in);
      System.out.println("podaj liczbe:");
      int number = scanner.nextInt();
    boolean pierwsze = true;
       if (number < 2){
           pierwsze = false;
         } else{
         for (int i = 2; i < number; i++){
             if (number % i == 0)
                 pierwsze = false;
             break; 
         }
         if (pierwsze)
             System.out.println("liczba jest pierwsza");
         else
             System.out.println("liczba nie jest pierwsza");
         
         }
      }
      

}