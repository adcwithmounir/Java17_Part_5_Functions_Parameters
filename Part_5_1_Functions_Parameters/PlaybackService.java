public class PlaybackService {

    public static String label(String show, int ep) {
        return show + " - episode " + ep;
    }

    int minutesLeft(int length, int watched) {
        if (watched >= length) return 0;
        return length - watched;
    }

    private void pause() throws InterruptedException {
        System.out.println("Pausing playback");
        Thread.sleep(300);
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println(label("Dark Lake", 3));
        PlaybackService service = new PlaybackService();
        System.out.println(service.minutesLeft(50, 20) + " minutes left");
        System.out.println(service.minutesLeft(50, 60) + " minutes left");
        service.pause();
        System.out.println("Playback resumed");
    }
}
