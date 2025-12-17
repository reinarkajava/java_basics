import java.util.ArrayList;

// Exercise 101.1: Book Class
class Book {
    private String title;
    private String publisher;
    private int year;

    public Book(String title, String publisher, int year) {
        this.title = title;
        this.publisher = publisher;
        this.year = year;
    }

    public String title() {
        return this.title;
    }

    public String publisher() {
        return this.publisher;
    }

    public int year() {
        return this.year;
    }

    @Override
    public String toString() {
        return this.title + ", " + this.publisher + ", " + this.year;
    }
}

// Exercise 101.4: StringUtils Helper Class
class StringUtils {
    public static boolean included(String word, String searched) {
        if (word == null || searched == null) {
            return false;
        }

        // Clean the search term: remove whitespace and make uppercase
        String cleanedSearched = searched.trim().toUpperCase();
        String cleanedWord = word.toUpperCase();

        return cleanedWord.contains(cleanedSearched);
    }
}

// Exercise 101.2 & 101.3: Library Class
class Library {
    private ArrayList<Book> books;

    public Library() {
        this.books = new ArrayList<Book>();
    }

    public void addBook(Book newBook) {
        this.books.add(newBook);
    }

    public void printBooks() {
        for (Book book : this.books) {
            System.out.println(book);
        }
    }

    public ArrayList<Book> searchByTitle(String title) {
        ArrayList<Book> found = new ArrayList<Book>();
        for (Book book : this.books) {
            if (StringUtils.included(book.title(), title)) {
                found.add(book);
            }
        }
        return found;
    }

    public ArrayList<Book> searchByPublisher(String publisher) {
        ArrayList<Book> found = new ArrayList<Book>();
        for (Book book : this.books) {
            if (StringUtils.included(book.publisher(), publisher)) {
                found.add(book);
            }
        }
        return found;
    }

    public ArrayList<Book> searchByYear(int year) {
        ArrayList<Book> found = new ArrayList<Book>();
        for (Book book : this.books) {
            if (book.year() == year) {
                found.add(book);
            }
        }
        return found;
    }
}


public class Books {
    public static void main(String[] args) {
        Library myLibrary = new Library();

        myLibrary.addBook(new Book("Cheese Problems Solved", "Woodhead Publishing", 2007));
        myLibrary.addBook(new Book("The Stinky Cheese Man and Other Fairly Stupid Tales", "Penguin Group", 1992));
        myLibrary.addBook(new Book("NHL Hockey", "Stanley Kupp", 1952));
        myLibrary.addBook(new Book("Battle Axes", "Tom A. Hawk", 1851));

        System.out.println("--- Search by Title: CHEESE ---");
        for (Book book : myLibrary.searchByTitle("CHEESE")) {
            System.out.println(book);
        }

        System.out.println("\n--- Search by Publisher: PENGUIN ---");
        for (Book book : myLibrary.searchByPublisher("PENGUIN  ")) {
            System.out.println(book);
        }

        System.out.println("\n--- Search by Year: 1851 ---");
        for (Book book : myLibrary.searchByYear(1851)) {
            System.out.println(book);
        }
    }
}