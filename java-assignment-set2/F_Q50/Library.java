public class Library {
    public static void main(String[] args) {
        Book[] books = {
            new Book("Java Basics"),
            new Book("Data Structures"),
            new Book("Algorithms")
        };

        System.out.println("--- Before borrowing ---");
        for (Book b : books) {
            System.out.println(b.getTitle() + " -> " + (b.isAvailable() ? "Available" : "Borrowed"));
        }

        books[1].borrowBook();

        System.out.println("--- After borrowing ---");
        for (Book b : books) {
            System.out.println(b.getTitle() + " -> " + (b.isAvailable() ? "Available" : "Borrowed"));
        }
    }
}
