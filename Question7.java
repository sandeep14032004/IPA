
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Author {

    private int authorId;
    private String authorName;

    public Author(int authorId, String authorName) {
        this.authorId = authorId;
        this.authorName = authorName;
    }

    public int getAuthorId() {
        return authorId;
    }

    public String getAuthorName() {
        return authorName;
    }
}

class Book {

    private int bookId;
    private String title;
    private String genre;
    private double price;
    private Author author;

    public Book(int bookId, String title, String genre, double price, Author author) {
        this.bookId = bookId;
        this.title = title;
        this.genre = genre;
        this.price = price;
        this.author = author;
    }

    public int getBookId() {
        return bookId;
    }

    public String getTitle() {
        return title;
    }

    public String getGenre() {
        return genre;
    }

    public double getPrice() {
        return price;
    }

    public Author getAuthor() {
        return author;
    }

    public void setPrice(double price) {
        this.price = price;
    }

}

public class Question7 {

    public static List<Book> getBooksBelongingToAGenre(List<Book> books, String genre) {
        List<Book> result = new ArrayList<>();
        for (Book b : books) {
            if (b.getGenre().equalsIgnoreCase(genre)) {
                result.add(b);
            }
        }
        if (result.isEmpty()) {
            System.out.println("Genre is not available in the list");
        }
        return result;
    }

    public static List<Book> calculateDiscountedPrice(List<Book> Books, String genre, double discount) {
        List<Book> result = new ArrayList<>();
        for (Book b : Books) {
            if (b.getGenre().equalsIgnoreCase(genre)) {
                double discountedPrice = b.getPrice() - (b.getPrice() * discount);
                b.setPrice(discountedPrice);
                result.add(b);
            }
        }
        if (result.isEmpty()) {
            System.out.println("Discounted books are unavailable in the given genre.");
        }

        return result;

    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        List<Book> books = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            int authorId = sc.nextInt();
            sc.nextLine();

            String authorName = sc.nextLine();
            Author author = new Author(authorId, authorName);

            int bookId = sc.nextInt();
            sc.nextLine();

            String title = sc.nextLine();
            String genre = sc.nextLine();

            double price = sc.nextDouble();
            sc.nextLine();

            books.add(new Book(bookId, title, genre, price, author));
        }

        String genre1 = sc.nextLine();
        String genre2 = sc.nextLine();
        double discount = Double.parseDouble(sc.nextLine());

        List<Book> genreBooks = getBooksBelongingToAGenre(books, genre1);

        for (Book b : genreBooks) {
            System.out.println("AuthorName: " + b.getAuthor().getAuthorName() + ", Title: " + b.getTitle());
        }

    }
}
