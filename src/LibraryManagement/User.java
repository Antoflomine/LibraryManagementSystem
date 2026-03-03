package LibraryManagement;
import java.util.Scanner;

public class User extends Admin {
	  Scanner sc = new Scanner(System.in);

	    public void menu() {
	        while (true) {
	            System.out.println("1. Display Books");
	            System.out.println("2. Get Books");
	            System.out.println("3. Back to role");
	            System.out.print("Enter your choice: ");
	            int choice = sc.nextInt();
	            switch (choice) {
	                case 1:
	                    displayBooks();
	                    break;
	                case 2:
	                    getBooks();
	                    break;
	                case 3:
	                    System.out.println("Back to role");
	                    return;
	                default:
	                    System.out.println("Enter valid choice");
	            }
	        }
	    }

	    public void getBooks() {
	        System.out.print("Get book by id or name? ");
	        String inp = sc.next();
	        int flag = 0;
	        if(inp.equalsIgnoreCase("id")) {
	            System.out.print("Enter id of the book you want? ");
	            int id = sc.nextInt();
	            System.out.print("How many books you want? ");
	            int quantity = sc.nextInt();
	            for(int i=0; i< libraryList.size(); i++) {
	                if(libraryList.get(i).getId() == id) {
	                    if(libraryList.get(i).getQuantity() > 0 && libraryList.get(i).getQuantity()>=quantity) {
	                        libraryList.get(i).reduceQuantity(quantity);
	                        System.out.println(quantity + " books has been issued");
	                        flag = 1;
	                    }
	                    else if(libraryList.get(i).getQuantity()<quantity) {
	                        System.out.println("We have only "+libraryList.get(i).getQuantity());
	                        flag = 1;

	                    }
	                }
	            }
	        } else if(inp.equalsIgnoreCase("name")) {
	            sc.nextLine();
	            System.out.print("Enter name of the book you want? ");
	            String name = sc.nextLine();
	            System.out.print("How many books you want? ");
	            int quantity = sc.nextInt();
	            for(int i=0; i<libraryList.size(); i++) {
	                if(libraryList.get(i).getBookName().equalsIgnoreCase(name) ) {
	                    if(libraryList.get(i).getQuantity() > 0 && libraryList.get(i).getQuantity()>=quantity) {
	                        libraryList.get(i).reduceQuantity(quantity);
	                        System.out.println(quantity + " books has been issued");
	                        flag = 1;
	                    } else if(libraryList.get(i).getQuantity()<quantity) {
	                        System.out.println("We have only "+libraryList.get(i).getQuantity()+" books");
	                        flag = 1;

	                    }
	                    
	                }
	            }
	        }
	        if(flag == 0) {
	            System.out.println("Out of stock");
	        }
	    }
	}