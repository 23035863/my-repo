import java.util.Scanner;

public class JavaApplication45 {

       public static void main(String[] args) {
           
           // MAD LIBS GAME
           
         Scanner scanner = new Scanner(System.in);
         
         String noun1;
         String adjective1;
         String verb;
         String adjective2;
         String noun2;
         
         System.out.print("Enter a noun");
         noun1 = scanner.nextLine();
         System.out.print("Enter another noun");
         noun2 = scanner.nextLine();
         System.out.println("Enter a noun");
         noun2 = scanner.nextLine();
         System.out.print("Enter a verb ending with -ing");
         verb = scanner.nextLine();
         System.out.print("Enter an adjective");
         adjective1 = scanner.nextLine();
         System.out.print("Enter a noun and an adjective");
         noun2  = scanner.nextLine();
         adjective2 = scanner.nextLine();
         
         
         
         System.out.println("\nI went to visit my boyfriend at " + noun1 +".");
         System.out.println("His name is " + noun2 +".");
         System.out.println(noun2 + " was so happy to see me. ");
         System.out.println("He started " + verb + " towards me.");
         System.out.println("He was wearing a " + adjective1 + "hoodie.");
         System.out.println( noun2 + "gave me a " + adjective2 + "gift.");
         
        scanner.close();
                 
           
           
           
                   
    }
    
}
