========================================
 LIBRARY MANAGEMENT SYSTEM
========================================

A simple console-based Library Management System built in Java.
It allows librarians to manage books, issue/return them to members,
and undo accidental deletions using a custom stack implementation.

----------------------------------------
FEATURES
----------------------------------------
- Add Book       : Add a new book with ID, title, author, and availability status.
- View Books     : List all books currently in the system.
- Update Book    : Edit the title/author of an existing book by ID.
- Delete Book    : Remove a book from the system (with Undo Delete support via a stack).
- Search Book    : Find a book by title.
- Issue Book     : Mark a book as issued and add it to the issued list.
- Return Book    : Mark a book as returned and remove it from the issued list.
- View Issued Books : Display all currently issued books.

----------------------------------------
PROJECT STRUCTURE
----------------------------------------
|
|- Main.java        - Entry point with the console menu loop.
|- Library.java      - Core logic: add/view/update/delete/search/issue/return books.
|- Book.java         - Model class representing a book (id, title, author, availability).
|- Node.java         - Node used for the singly linked list (IssuedList).
|- IssuedList.java    - Singly linked list tracking currently issued books.
 - Stack.java        - Array-based stack used to support "undo delete".

----------------------------------------
DATA STRUCTURES USED
----------------------------------------
- Array              : Stores the master list of books (Book[] books) in Library.
- Singly Linked List  : Tracks issued books (IssuedList), allowing dynamic add/remove.
- Stack              : Stores deleted books temporarily so the last delete can be
                        undone (Stack).

----------------------------------------
HOW TO COMPILE & RUN
----------------------------------------
1. Compile all Java files:
   javac *.java

2. Run the program:
   java Main

----------------------------------------
USAGE
----------------------------------------
On running the program, you'll see a menu:

   LIBRARY MENU
   1. Add Book
   2. View Book
   3. Update Book
   4. Delete Book
   5. Search Book
   6. Issue Book
   7. Return Book
   8. View Issued Book
   9. Exit
   Enter Choice:

Enter the number corresponding to the action you want to perform,
and follow the on-screen prompts.

Delete Book submenu:
   1. Book Delete
   2. Undo Delete
   3. Back to Menu

----------------------------------------
KNOWN LIMITATIONS
----------------------------------------
- Book storage uses a fixed-size array (Book[30]), so the system supports a maximum of 30 books.
- The undo stack (Book[20]) supports up to 20 undoable deletions.
- No persistent storage - all data is lost when the program exits (in-memory only).
- Minimal input validation (e.g., no duplicate ID checks, no bounds checking against array capacity).
- Mixing sc.nextInt() and sc.nextLine() requires care; some methods already handle this with an extra sc.nextLine() call.
