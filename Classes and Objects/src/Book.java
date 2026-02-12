public class Book {

    static int totalNoOfBooks;
    String title;
    String author;
    String isbn;

    boolean isBorrowed;

    static {
        totalNoOfBooks = 0;
    }

    {//Object init
        totalNoOfBooks++;
    }

    Book(String isbn, String title, String author) {
        this.isbn = isbn;
        this.title = title;
        this.author = author;
    }

    //constructor chaining
    //enforcement of isbn field happened
    //here the isbn must be initialized, we made it mandatory
    Book(String isbn) {
        this(isbn, "Unknown", "Unknown");
    }

    static int getTotalBooks() {
        return totalNoOfBooks;
    }

    void borrowBook() {
        if (!isBorrowed) {
            this.isBorrowed = true;
            System.out.println("Enjoy "+title);
        } else {
            System.out.println("This book is already borrowed 🥲🥲");
        }
    }

    void returnBook() {
        if(isBorrowed){
            this.isBorrowed = false;
            System.out.println("Hope you enjoyed, Please leave a review");
        }
        else{
            System.out.println("This book is already in the library.");
        }
    }


    public static void main(String[] args) {
        Book designOfThings = new Book("1", "Design", "Author");
        Book myBook = new Book("2");

        System.out.println(Book.getTotalBooks());

        designOfThings.borrowBook();
        myBook.borrowBook();

        designOfThings.borrowBook();
        designOfThings.returnBook();
        designOfThings.returnBook();

    }
}