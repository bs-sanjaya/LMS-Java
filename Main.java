import java.util.Scanner;

public class Main {
    public static void main(String[] args){

        //Library//
        Scanner sc = new Scanner(System.in);
        Library library = new Library();

        while (true) {
            System.out.println("LIBRARY MENU");
            System.out.println("1. Add Book");
            System.out.println("2. View Book");
            System.out.println("3. Update Book");
            System.out.println("4. Delete Book");
            System.out.println("5. Search Book");
            System.out.println("6. Issue Book");
            System.out.println("7. Return Book");
            System.out.println("8. View Issued Book");
            System.out.println("9. Exit");
            System.out.print("Enter Choice: "+"\n");

            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    library.addBook();
                    break;
                case 2:
                    library.viewBook();
                    break;
                case 3:
                    library.updateBook();
                    break;
                case 4:
                    library.deleteBook();
                    break;
                case 5:
                    library.searchBook();
                    break;
                case 6:
                    library.issueBook();
                    break;
                case 7:
                    library.returnBook();
                    break;
                case 8:
                    library.issuedList.display();
                    break;
                case 9:
                    System.out.println("Thank You!");
                    sc.close();
                    System.exit(0);
            
                default:
                    System.out.println("Invalid Choice!");
            }
        }

    }
}