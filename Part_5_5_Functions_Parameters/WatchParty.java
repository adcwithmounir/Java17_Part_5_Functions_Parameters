class Guest {
    static final int MAX_GUESTS = 5;
    private static int count;
    private String name;
    private int number;

    Guest(String name) {
        this.name = name;
        number = ++count;
    }

    String badge() { return "#" + number + " " + name; }

    static int seatsLeft() {
        return MAX_GUESTS - count;
    }
}

public class WatchParty {
    public static void main(String[] args) {
        System.out.println("Seats: " + Guest.seatsLeft());
        Guest ana = new Guest("Ana");
        Guest ben = new Guest("Ben");
        System.out.println(ana.badge());
        System.out.println(ben.badge());
        System.out.println("Seats: " + Guest.seatsLeft());
    }
}
