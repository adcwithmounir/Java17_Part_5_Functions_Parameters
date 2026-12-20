class Subscription {
    private String plan;
    private int screens;

    Subscription(String plan, int screens) {
        this.plan = plan;
        this.screens = screens;
    }

    public String plan() { return plan; }

    public boolean canWatch(int devices) {
        return devices <= screens;
    }
}

public class StreamingApp {
    public static void main(String[] args) {
        Subscription ana = new Subscription("Premium", 4);
        System.out.println("Ana: " + ana.plan());
        System.out.println("3 devices: " + ana.canWatch(3));
        System.out.println("5 devices: " + ana.canWatch(5));
    }
}
