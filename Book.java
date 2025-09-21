package task_1;

public class Book {
    private String name;
    private Author[] authors; // одна или более авторов
    private double price;
    private int qty = 0;

    // Конструктор без qty (qty по умолчанию 0)
    public Book(String name, Author[] authors, double price) {
        this.name = name;
        // делаем защитную (shallow) копию массива, чтобы нельзя было менять ссылку извне
        this.authors = authors == null ? new Author[0] : authors.clone();
        this.price = price;
    }

    // Конструктор с qty
    public Book(String name, Author[] authors, double price, int qty) {
        this(name, authors, price);
        this.qty = qty;
    }

    public String getName() {
        return name;
    }

    // возвращаем копию массива, чтобы внешний код не менял внутренний массив напрямую
    public Author[] getAuthors() {
        return authors.clone();
    }

    public double getPrice() {
        return price;
    }
    public void setPrice(double price) {
        this.price = price;
    }

    public int getQty() {
        return qty;
    }
    public void setQty(int qty) {
        this.qty = qty;
    }

    // дополнительный удобный метод: имена авторов через запятую
    public String getAuthorNames() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < authors.length; i++) {
            sb.append(authors[i].getName());
            if (i < authors.length - 1) sb.append(", ");
        }
        return sb.toString();
    }

    // toString должен возвращать:
    // "Book[name=?,authors={Author[name=?,email=?,gender=?],......},price=?,qty=?]"
    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append("Book[name=").append(name).append(",authors={");
        for (int i = 0; i < authors.length; i++) {
            sb.append(authors[i].toString());
            if (i < authors.length - 1) sb.append(",");
        }
        sb.append("},price=").append(price).append(",qty=").append(qty).append("]");
        return sb.toString();
    }
}
