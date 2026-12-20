public class BingeNight {

    static int total(int... minutes) {
        int sum = 0;
        for (int m : minutes) sum += m;
        return sum;
    }

    static void queue(String user, String... shows) {
        System.out.println(user + " queued " + shows.length);
        if (shows.length > 0)
            System.out.println("Up next: " + shows[0]);
    }

    public static void main(String[] args) {
        System.out.println("Tonight: " + total(48, 52, 50) + " min");
        System.out.println("Nothing yet: " + total() + " min");
        queue("Ana", "Dark", "Lupin");
        String[] picks = {"Dune", "Arcane"};
        queue("Ben", picks);
        queue("Chloe");
    }
}
