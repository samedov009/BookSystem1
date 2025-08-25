public class Main {

    public static void main(String[] args) {
        Library library = new Library();

        library.addBook(new Book("Qara Heyat", "Hesen.M" , 2010));
        library.addBook(new Book("Sadelik", "Teymur.A", 2011));
        library.addBook(new Book("Fedakarliq", "Solmaz.E", 1999));

        System.out.println();

        library.AllBooks();

        System.out.println();

        library.removeBookByTitle("Sadelik");

        System.out.println();

        library.AllBooks();
    }
}