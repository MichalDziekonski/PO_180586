public class Magazine extends LibraryItem{
    private int pages;

    public Magazine(int id, String title, int pages) {
        super(id, title);
        this.pages = pages;
    }

    @Override
    public int getLoanDays() {
        return 14;
    }
}
