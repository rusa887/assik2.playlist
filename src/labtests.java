public class labtests {
    private static int passed = 0;
    private static int failed = 0;

    private static void check(String name, boolean condition) {
        if (condition) {
            passed++;
            System.out.println("PASS " + name);
        } else {
            failed++;
            System.out.println("FAIL " + name);
        }
    }

    public static void main(String[] args) {
        artist a = new artist("Темный принцц", "Инди поп", 2020);
        song s = new song("Папа", a, 185);
        playlist p = new playlist("Свага", 5);
        System.out.println("=== NORMAL TESTS ===");
        check("Artist name", a.getName().equals("Темный принцц"));
        check("Song duration", s.duration().equals("3:05"));
        check("Add song", p.add(s));
        s.play();
        check("Like accepted", s.like());

        System.out.println("\n=== BOUNDARY TESTS ===");
        check("Minimum debut year", new artist("Test", "Pop", 1900).getDebutYear() == 1900);
        check("Maximum duration", new song("Test", a, 3600).getSeconds() == 3600);
        check("Minimum capacity", new playlist("Test", 1).getCapacity() == 1);

        System.out.println("\n=== INVALID TESTS ===");
        check("Invalid artist", new artist("", null, 0).getName().equals("Unknown artist"));
        check("Invalid duration", new song("Test", a, -10).getSeconds() == 0);
        check("Reject duplicate", !p.add(s));
        check("Extra like rejected", !s.like());

        System.out.println("\n=== COPY TEST ===");
        song[] copy = p.getSongs();
        copy[0] = null;
        check("Array copy", p.get(0) == s);

        System.out.println("\n=== RESULTS ===");
        System.out.println("Passed: " + passed);
        System.out.println("Failed: " + failed);
    }
}
