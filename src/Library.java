import java.util.ArrayList;

public class Library {

    static ArrayList<Book> books = new ArrayList<>();


    public void addBook(Book book) {
        books.add(book);
        System.out.println("Kitab elave edildi. Kitab : " + book.getTitle());
    }
    public void removeBookByTitle(String title) {
        for (Book b : books) {
            if (b.getTitle().equalsIgnoreCase(title)) {
                books.remove(b);
            }else {
                System.out.println("Bele bir kitab yoxdur!");
            }
        }
    }
    void AllBooks() {
        if (books.isEmpty()) {
            System.out.println("Kitabxana bosdur. ");
        }
        else {
            System.out.println("------ Kitabxanadaki kitablar ---------");
            for (Book book : books) {
                System.out.println(book);
            }
        }

    }
}
