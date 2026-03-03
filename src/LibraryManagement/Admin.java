package LibraryManagement;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Admin {
        Scanner sc = new Scanner(System.in);
        static List<Library> libraryList = new ArrayList<>();

        public void menu() {
            while (true) {
                System.out.println("1. Add Books");
                System.out.println("2. Update Books");
                System.out.println("3. Display Books");
                System.out.println("4. Back to role");
                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();
                switch (choice) {
                    case 1:
                        addBooks();
                        break;
                    case 2:
                        updateBooks();
                        break;
                    case 3:
                        displayBooks();
                        break;
                    case 4:
                        System.out.println("Back to role");
                        return;
                    default:
                        System.out.println("Enter valid choice");
                        break;
                }
            }
        }

        public void addBooks() {
//            System.out.print("Enter book id: ");
//            int id = sc.nextInt();
            sc.nextLine();
            System.out.print("Enter book name: ");
            String name = sc.nextLine();
            System.out.print("Enter book author: ");
            String author = sc.nextLine();
            System.out.print("Enter book availability: ");
            int avail = sc.nextInt();

            libraryList.add(new Library(name, author, avail));
            System.out.println(avail + " books has been added successfully");
        }

        public void updateBooks() {
            System.out.print("Enter which book id you want to update? ");
            int id = sc.nextInt();
            int flag = 0;
            for(Library lib : libraryList) {
                if(lib.getId() == id) {
                    sc.nextLine();
                    System.out.print("Enter book name: ");
                    String name = sc.nextLine();
                    lib.setBookName(name);
                    System.out.print("Enter book author: ");
                    String author = sc.nextLine();
                    lib.setAuthor(author);
                    System.out.print("Enter book availability: ");
                    int avail = sc.nextInt();
                    lib.setQuantity(avail);
                    flag = 1;
                }
            }
            if(flag == 0) {
                System.out.println("No book found with this id");
            } else {
                System.out.println("Book has been updated");
            }
        }

        public void displayBooks() {
            if(libraryList.isEmpty()) {
                System.out.println("No books available");
            }
            else {
                System.out.println("--------------------------Books Available--------------------------------------");
                for(Library lib : libraryList) {
                    lib.display();
                }
            }
            System.out.println("----------------------------------------------------------------------------------");
        }
}