import java.util.Scanner;

public class Task03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        char input;

        System.out.print("Enter Character: ");
        input = sc.next().charAt(0);

        System.out.print("The given Character \""+input+"\" is ");

        input = Character.toUpperCase(input);

        switch (input) {
            case 'A':
                System.out.println("vowel.");
                break;
            case 'E':
                System.out.println("vowel.");
                break;
            case 'I':
                System.out.println("vowel.");
                break;
            case 'O':
                System.out.println("vowel.");
                break;
            case 'U':
                System.out.println("vowel.");
                break;
            case 'Y':
                System.out.println("semi-vowel.");
                break;
            default:
                if((input>='A') && (input<='Z')){
                    System.out.println("consonent.");
                    break;
                }

                System.out.println("non alphabetic character.");

                
        }
    }
}
