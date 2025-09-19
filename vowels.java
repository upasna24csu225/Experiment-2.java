import java.util.Scanner;

public class Vowels {
    public static void main(String args[]) {
        Scanner scan = new Scanner(System.in);   
        System.out.println("UPASNA 24CSU225");
        System.out.print("Enter a character: ");
        
        char input = scan.next().charAt(0);      
        input = Character.toLowerCase(input);   
        
        if (input >= 'a' && input <= 'z') {
            if (input == 'a' || input == 'e' || input == 'i' || input == 'o' || input == 'u') {
                System.out.println(input + " is a vowel.");
            } else {
                System.out.println(input + " is a consonant.");
            }
        } else {
            System.out.println("Invalid input");
        }
        
        scan.close();
    }
}