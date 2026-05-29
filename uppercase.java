
import java.util.Scanner;

class uppercase {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // NAME//
        System.out.print("ENTER YOUR FIRST NAME:");
        String First_name = sc.next();
        System.out.print("ENTER YOUR LAST NAME:");
        String Last_name = sc.next();

        First_name = First_name.toUpperCase();
        Last_name = Last_name.toUpperCase();

        System.out.println("FullName:" + First_name + " " + Last_name);
        sc.close();

    }
}