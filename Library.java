import java.util.Scanner;

public class Library {
    Stack stack = new Stack();
    IssuedList issuedList = new IssuedList();

    Scanner sc = new Scanner(System.in);

    Book[] books = new Book[30];
    int count = 0;

    public void addBook(){
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Book Title: ");
        String title = sc.nextLine();

        System.out.print("Enter Author Name: ");
        String author = sc.nextLine();

        System.out.print("Book Available: ");
        String availableInput = sc.nextLine();
        boolean available = availableInput.equalsIgnoreCase("yes");

        books[count] = new Book(id, title, author, available);
        count++;

        System.out.println("\nBook Added Successfully!\n");
    }

    public void viewBook(){
        if(count == 0){
            System.out.println("\nNo Books in System!\n");
            return;
        }
        System.out.println("\nBOOK LIST");

        for(int i=0; i<count; i++){
            System.out.print("Book ID: "+ books[i].id+ " | ");
            System.out.print("Book Name: "+ books[i].title+ " | ");
            System.out.print("Author: "+ books[i].author+ " | ");
            System.out.println("Book Available: "+ books[i].available);
        }
        System.out.println(" ");
    }

    public void updateBook(){
        if(count == 0){
            System.out.println("\nNo Books in System!\n");
            return;
        }

        System.out.print("Enter Book ID to Update: ");
        int id = sc.nextInt();
        sc.nextLine();

        boolean found = false;

        for(int i = 0; i<count; i++){
            if(books[i].id == id){
                    found = true;
                System.out.println("\nCurrent Details");
                System.out.println("Title: "+books[i].title);
                System.out.println("Author: "+books[i].author);

                System.out.print("\nEnter New Title: ");
                books[i].title = sc.nextLine();

                System.out.print("Enter New Author: ");
                books[i].author = sc.nextLine();

                System.out.println("\nBook Update Successfully!\n");
                break;
            }
        }
        if(!found){
            System.out.println("\nBook Not Found!\n");
        }
    }

    public void deleteBook(){
        System.out.println("\n1. Book Delete");
        System.out.println("2. Undo Delete");
        System.out.println("3. Back to Menu");
        System.out.println("Enter Choice: ");
        int choice = sc.nextInt();

        boolean found = false;

        if(choice == 1){
            if(count == 0){
                System.out.println("\nNo Books System!\n");
                return;
            }
            System.out.println("Enter Book ID to Delete: ");
            int id = sc.nextInt();
            sc.nextLine();

            for(int i=0; i<count; i++){
                if(books[i].id == id){
                    found = true;
                    System.out.println("\nBook Found!");
                    System.out.println("Title: "+books[i].title);
                    System.out.println("Author: "+books[i].author);

                    stack.push(books[i]);

                    for(int j = i; j<count-1; j++){
                        books[j] = books[j+1];
                    }
                    books[count-1] = null;
                    count--;

                    System.out.println("\nBook Deteled Successfully!\n");
                    break;
                }
            
            }
        
            if(!found){
                System.out.println("\nBook Not Found!\n");
            }
        }
        else if(choice == 2){
            undoDelete();
        }
    }

    public void undoDelete(){
        if(stack.isEmpty()){
            System.out.println("Nothing to Undo!");
            return;
        }
        Book deleteBook = stack.pop();

        books[count] = deleteBook;
        count++;
        System.out.println("\nBook Restored Successfully!\n");
    }

    public void searchBook(){
        if(count == 0){
            System.out.println("\nNo Books System!\n");
            return;
        }

        sc.nextLine();
        System.out.println("Enter Book Name to Search: ");
        String name = sc.nextLine();

        boolean found = false;

        for(int i=0; i<count; i++){
            if(books[i].title.trim().equalsIgnoreCase(name)){
                    found = true;
                System.out.println("\nBook Found!");
                System.out.print("Book ID: "+ books[i].id+ " | ");
                System.out.print("Book Name: "+ books[i].title+ " | ");
                System.out.print("Author: "+ books[i].author+ " | ");
                System.out.println("Book Available: "+ books[i].available +"\n");
            }
        }
        if(!found){
            System.out.println("\nBook Not Found!\n");
        }
    }

    public void issueBook(){
        if(count == 0){
            System.out.println("\nNo Books System!\n");
            return;
        }
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for(int i=0; i<count; i++){
            if(books[i].id == id){
                    found= true;
                if(books[i].available){
                    books[i].available = false;
                    issuedList.add(books[i]);
                    System.out.println("\nBook Issued Successfully!\n");

                }
                else{
                    System.out.println("\nBook is Not Available!\n");
                }
                break;
            }
        }
        if(!found){
            System.out.println("\nBook Not Found!\n");
        }
        
    }

        public void returnBook(){
        if(count == 0){
            System.out.println("\nNo Books System!\n");
            return;
        }
        sc.nextLine();
        System.out.print("Enter Book ID: ");
        int id = sc.nextInt();

        boolean found = false;

        for(int i=0; i<count; i++){
            if(books[i].id == id){
                    found= true;
                if(!books[i].available){
                    books[i].available = true;
                    issuedList.remove(books[i].id);
                    System.out.println("\nBook Returned Successfully!\n");
                }
                else{
                    System.out.println("\nBook is already available in library.\n");
                }
                break;
            }
        }
        if(!found){
            System.out.println("\nBook Not Found!\n");
        }
        
    }
}