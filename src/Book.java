public class Book {

    private String title;
    private String author;
    private String ISBN ;
    private int totalCopies;
    private int availableCopies;

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }

    public String getISBN() {
        return ISBN;
    }

    public void setISBN(String ISBN) {
        this.ISBN = ISBN;
    }

    public int getTotalCopies() {
        return totalCopies;
    }

    public void setTotalCopies(int totalCopies) {
        this.totalCopies = totalCopies;
    }

    public int getAvailableCopies() {
        return availableCopies;
    }

    public void setAvailableCopies(int availableCopies) {
        if(availableCopies < 0)
        {
            throw new IllegalArgumentException("Available copies cannot be negative");

        }
        if(availableCopies > this.totalCopies)
        {
            throw new IllegalArgumentException("Available copies cannot exceed total copies");

        }
        this.availableCopies = availableCopies;
    }
}
