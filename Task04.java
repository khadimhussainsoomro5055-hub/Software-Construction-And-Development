import java.util.Scanner;

public class Task04 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int pin = 1966;
        int input;
        int attempt=3;

        do{
            System.out.print("please enter your pin (0-9): ");
            try {
                input = sc.nextInt();
            } catch (Exception e) {
                System.out.println("Invalid pin");
                attempt--;
                sc.nextLine();
                continue;
            }
            if(pin==input){
                System.out.println("Welcome To Apna ATM");
            }
            else{
                System.out.println("Invalid pin");
                attempt--;
            }
        }while(attempt>0 && attempt<=3);

        if(attempt==0){
            System.out.println("out of attempts contact with your bank");
        }

    }    
}
