package LibraryManagement;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Admin admin = new Admin();
        User user = new User();
        while(true) {
            System.out.println("1. Admin");
            System.out.println("2. User");
            System.out.println("3. Exit");
            System.out.print("Enter your role? ");
            int role = sc.nextInt();
            switch (role) {
                case 1:
                    admin.menu();
                    break;
                case 2:
                    user.menu();
                    break;
                case 3:
                    System.out.println("Exiting...");
                    return;
                default:
                    System.out.println("Enter valid role!");
            }
        }
    }
}