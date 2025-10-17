
import java.util.Scanner;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

public class MainProgram {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        List<Book> books = new ArrayList<>();

        while (true) {
            System.out.println("Input the name of the book, empty stops: ");
            String name = scanner.nextLine();
            if (name.isEmpty()) {
                break;
            }
            System.out.println("Input the age recommendation: ");
            String ageString = scanner.nextLine();
            if (ageString.isEmpty()) {
                continue;
            }
            int age = 0;
            try {
                age = Integer.parseInt(ageString);
            } catch (Exception e) {
                continue;
            }
            books.add(new Book(name, age));
        }
        System.out.println(books.size() + " books in total.\n");
        System.out.println("Books:");
        orderByAgeRating(books).stream().forEach(s -> System.out.println(s));
    }

    public static List<Book> orderByAgeRating(List<Book> books) {
        if (books == null) {
            throw new NullPointerException("The list of books cannot be null.");
        }
        Comparator<Book> comparator = Comparator
                .comparing(Book::getAge)
                .thenComparing(Book::getName);

        Collections.sort(books, comparator);

        return books;
    }
}
