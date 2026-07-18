public class Stack {

    Book[] stack = new Book[20];
    int top = -1;

    public void push(Book book){
        top++;
        stack[top] = book;
    }

    public Book pop(){
        if(top == -1){
            return null;
        }
        Book book = stack[top];
        top--;
        return book;
    }

    public boolean isEmpty(){
        return top == -1;
    }
}
