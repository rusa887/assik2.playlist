public class main {
    public static void main(String[] args) {
        artist artist1 = new artist("Темный принцц", "Инди поп", 2020);
        artist artist2 = new artist("РустемаОуджибударенко", "Эмо рок", 2024);
        song song1 = new song("Папа", artist1, 185);
        song song2 = new song("Утекай", artist1, 165);
        song song3 = new song("Дисс на Айту", artist2, 179);
        song song4 = new song("Adelina", artist2, 192);

        System.out.println("=== ARTISTS ===");
        System.out.println(artist1);
        System.out.println(artist2);

        System.out.println("\n=== INVALID DATA ===");
        artist invalidArtist = new artist("", null, 3000);
        song invalidSong = new song("", null, -50);
        System.out.println(invalidArtist);
        System.out.println(invalidSong);

        playlist playlist1 = new playlist("Свага", 10);
        playlist playlist2 = new playlist("Диссы", 5);
        playlist1.add(song1);
        playlist1.add(song2);
        playlist1.add(song3);
        playlist2.add(song3);
        playlist2.add(song4);

        playlist1.playAll();
        playlist1.playAll();
        playlist2.playAll();
        song1.like();
        song2.like();
        song3.like();
        song3.like();
        song4.like();

        System.out.println("\n=== PLAYLISTS ===");
        playlist1.printReport();
        System.out.println();
        playlist2.printReport();

        System.out.println("\n=== SHARED SONG ===");
        System.out.println("Свага: " + playlist1.get(2).getPlays());
        System.out.println("Диссы: " + playlist2.get(0).getPlays());
        System.out.println("Same object: " + (playlist1.get(2) == playlist2.get(0)));

        System.out.println("\n=== MOVE UP ===");
        playlist1.moveUp(2);
        playlist1.printReport();

        System.out.println("\n=== REMOVE ===");
        song removed = playlist1.remove(0);
        System.out.println("Removed: " + removed.getTitle());
        playlist1.printReport();

        System.out.println("\n=== MOST PLAYED ===");
        System.out.println(playlist1.mostPlayed());

        System.out.println("\n=== ARRAY COPY TEST ===");
        song[] copy = playlist1.getSongs();
        copy[0] = null;
        System.out.println("Copy: " + copy[0]);
        System.out.println("Original: " + playlist1.get(0));
        System.out.println("Playlist is protected: " + (playlist1.get(0) != null));
    }
}
