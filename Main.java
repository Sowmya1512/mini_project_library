
// import java.util.*;
// public class Main {
//     public static void main(String[] args){
//         LibraryService s = new LibraryService();
//         s.addBook(new Book(1, "Java", "Oracle"));
//         System.out.println(s.getAll());
//     }
// }



import java.util.Scanner;
import model.Book;
import service.LibraryService;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        LibraryService ls = new LibraryService();

        ls.addBook(new Book(1, "Java Basics", "James Gosling"));
        ls.addBook(new Book(2, "Algorithms", "CLRS"));
        ls.addBook(new Book(3, "Data Structures", "Mark Allen"));

        while (true) {
            System.out.println("\n=== Library Menu ===");
            System.out.println("1. View all books");
            System.out.println("2. Search book");
            System.out.println("3. Issue book");
            System.out.println("4. Return book");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");

            int ch = sc.nextInt();

            switch (ch) {
                case 1:
                    for (Book b : ls.getAllBooks()) {
                        System.out.println(b);
                    }
                    break;

                case 2:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    Book b = ls.search(id);
                    System.out.println(b != null ? b : "Book not found.");
                    break;

                case 3:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    System.out.println(ls.issueBook(id) ? "Book issued!" : "Cannot issue.");
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    id = sc.nextInt();
                    System.out.println(ls.returnBook(id) ? "Book returned!" : "Cannot return.");
                    break;

                case 5:
                    System.out.println("Bye!");
                    System.exit(0);

                default:
                    System.out.println("Invalid choice!");
            }
        }
    }
}
