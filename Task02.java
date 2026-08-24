import java.util.Scanner;
public class Task02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        char input;

        System.out.print("Enter Any character: ");
        input  = sc.next().charAt(0);

        System.out.print("ASCII of Character "+input+" is: "+(int)input);
    }
}
