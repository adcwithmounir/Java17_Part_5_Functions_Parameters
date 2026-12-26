class Viewer {
    String name;
    int points = 100;

    Viewer(String name) { this.name = name; }
}

class Rewards {
    static void addBonus(int points) { points += 50; }

    static int withBonus(int points) { return points + 50; }

    static void reward(Viewer v) { v.points += 50; }

    static void replace(Viewer v) { v = new Viewer("Guest"); }
}

public class LoyaltyRewards {
    public static void main(String[] args) {
        Viewer ana = new Viewer("Ana");
        Rewards.addBonus(ana.points);
        System.out.println("addBonus: " + ana.points);
        ana.points = Rewards.withBonus(ana.points);
        System.out.println("withBonus: " + ana.points);
        Rewards.reward(ana);
        System.out.println("reward: " + ana.points);
        Rewards.replace(ana);
        System.out.println("replace: " + ana.name + " " + ana.points);
    }
}
