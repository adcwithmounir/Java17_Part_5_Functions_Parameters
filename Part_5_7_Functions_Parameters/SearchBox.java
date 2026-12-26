class Search {
    static String find(String title) { return "title " + title; }

    static String find(int year) { return "year " + year; }

    static String find(String title, int year) {
        return title + " from " + year;
    }

    static String find(String... titles) {
        return titles.length + " titles";
    }

    static String find(Object other) { return "other " + other; }
}

public class SearchBox {
    public static void main(String[] args) {
        System.out.println(Search.find("Dune"));
        System.out.println(Search.find(2021));
        System.out.println(Search.find("Dune", 2021));
        System.out.println(Search.find("Dune", "Heat", "Alien"));
        System.out.println(Search.find(8.5));
    }
}
