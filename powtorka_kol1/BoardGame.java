public class BoardGame extends LibraryItem{
    private int players;

    public BoardGame(int id, String title, int players) {
        super(id, title);
        this.players = players;
    }

    @Override
    public int getLoanDays() {
        return 7;
    }
}
