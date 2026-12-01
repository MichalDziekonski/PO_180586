public class Book extends LibraryItem implements Reservable{
    private String autor;

    public Book(int id, String title, String Autor) {
        super(id, title);
        this.autor = autor;
    }

    @Override
    public int getLoanDays() {
        return 30;
    }

    @Override
    public void reserve() {

    }

    @Override
    public boolean isReserved() {
        return false;
    }
}
