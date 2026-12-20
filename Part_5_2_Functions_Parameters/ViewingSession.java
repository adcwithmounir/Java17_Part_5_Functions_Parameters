public class ViewingSession {

    private final String user;
    private final int limit = 120;
    private final StringBuilder log = new StringBuilder();
    private int watched;

    ViewingSession(String user) {
        this.user = user;
    }

    void watch(String show, int minutes) {
        final int before = watched;
        watched += minutes;
        log.append(show).append(" ");
        System.out.println(user + ": " + before + " -> " + watched + " of " + limit);
    }

    public static void main(String[] args) {
        ViewingSession session = new ViewingSession("Ana");
        System.out.println(session.user + " starts watching");
        session.watch("Dune", 45);
        session.watch("Dark Lake", 50);
        System.out.println("Watched: " + session.log);
    }
}
