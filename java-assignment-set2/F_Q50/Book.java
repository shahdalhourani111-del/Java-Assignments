public class Book {
    private String title;
    private boolean available;

    public Book(String title) {
        this.title = title;
        this.available = true;
    }

    public String getTitle() { return title; }
    public boolean isAvailable() { return available; }

    public void borrowBook() {
        if (available) {
            available = false;
            System.out.println("You borrowed: " + title);
        } else {
            System.out.println(title + " is already borrowed.");
        }
    }

    public void returnBook() {
        if (!available) {
            available = true;
            System.out.println("You returned: " + title);
        } else {
            System.out.println(title + " was not borrowed.");
        }
    }
}
