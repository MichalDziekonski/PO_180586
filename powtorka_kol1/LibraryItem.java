public abstract class LibraryItem {
    private final int id;
    private final String title;
    private static int numberOfItems;

    public LibraryItem(int id, String title) {
        if (id < 0) {
            throw new IllegalStateException("Id nie może byc nizsze niz 0");
        }
        if (title == null || title.isBlank()) {
            throw new IllegalStateException("Tytul nie moze byc pusty");
        }

        this.id = id;
        this.title = title;
        numberOfItems++;
    }

    public int getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public static int getNumberOfItems() {
        return numberOfItems;
    }

    public abstract int getLoanDays();

    public String getInformation() {
        return "Tytuł: " + title + ", liczba dni wypożyczenia: " + getLoanDays();
    }

    @Override
    public String toString() {
        return "Book: " + title + " - " + getLoanDays();
    }
}
