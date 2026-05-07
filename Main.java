import java.util.*;
public class Main {
    static int correctPin = 1234;
    static void check(int pin){
        if(pin == correctPin) System.out.println("Unlocked");
        else System.out.println("Access Denied");
    }
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter PIN: ");
        int pin = sc.nextInt();
        check(pin);
    }
}
