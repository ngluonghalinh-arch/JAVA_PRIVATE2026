public class Book extends Product {
    private String author;

    public Book(String id, String name, double price, int stock, String author) {
        super(id, name, price, stock);
        setAuthor(author);
    }

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        if (author == null || author.isBlank()) {
            throw new IllegalArgumentException("Tên tác giả không được để trống.");
        }
        this.author = author;
    }

    @Override
    public boolean isExpensive() {
        return getPrice() > 20000;
    }
}
