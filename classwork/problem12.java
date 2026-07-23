import java.util.Scanner;
public class problem12 {
    public static void main(String[] args) {
        try (Scanner sc = new Scanner(System.in)) {
            System.out.println("Enter 1 number:  ");
            int a = sc.nextInt();
            System.out.println("Enter 2 number:  ");
            int b = sc.nextInt();
            System.out.println("Enter 3 number:  ");
            int c = sc.nextInt();
            if (a > b && a > c) {
                System.out.println("Largest number is: " + a);
            } else if (b > c) {
                System.out.println("Largest number is:" + b);
            } else {
                System.out.println("Largest number is:" + c);
            }
        }
    }
}
