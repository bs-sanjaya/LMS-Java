
public class IssuedList {
    Node head;

    public void add(Book book){
        Node newNode = new Node(book);

        if(head == null){
            head = newNode;
        }
        else{
            Node current = head;

            while(current.next != null){
                current = current.next;
            }
            current.next = newNode;
        }
        System.out.println("Book added to Issued List");
    }

    public void display(){
        if(head == null){
            System.out.println("No Issued Book!");
            return;
        }
        Node current = head;
        System.out.println("\nIssued Books");

        while(current != null){
            System.out.print("Book ID: "+current.book.id +" | ");
            System.out.print("Title: "+current.book.title +" | ");
            System.out.println("Author: "+current.book.author );
            
            current = current.next;
        }
        System.out.println(" ");
    }

    public void remove(int id){
        
        if(head == null){
            return;
        }
        
        if(head.book.id == id){
            head = head.next;
            return;
        }

        Node current = head;

        while(current.next != null){
            if(current.next.book.id == id){
                current.next = current.next.next;
                return;
            }
            current = current.next;
        }
    }
}
