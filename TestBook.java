package task_1;

public class TestBook {
    public static void main(String[] args) {
        // Создаём массив авторов
        Author[] authors = new Author[2];
        authors[0] = new Author("Tan Ah Teck", "AhTeck@somewhere.com", 'm');
        authors[1] = new Author("Paul Tan", "Paul@nowhere.com", 'm');

        // Создаём книгу
        Book javaDummy = new Book("Java for Dummy", authors, 19.99, 99);

        // Печатаем книгу — вызывается toString()
        System.out.println(javaDummy);

        // Доп. проверки
        System.out.println("Цена: " + javaDummy.getPrice());
        System.out.println("Количество: " + javaDummy.getQty());
        System.out.println("Имена авторов: " + javaDummy.getAuthorNames());

        // Изменим qty и цену и снова напечатаем
        javaDummy.setPrice(17.99);
        javaDummy.setQty(120);
        System.out.println("После изменения: " + javaDummy);
    }
}
