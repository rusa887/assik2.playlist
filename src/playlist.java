public class playlist {
    private final String name;
    private final song[] songs;
    private int count;

    public playlist(String name, int capacity) {
        this.name = name == null || name.isBlank() ? "New playlist" : name;
        if (capacity < 1) capacity = 1;
        else if (capacity > 100) capacity = 100;
        songs = new song[capacity];
        count = 0;
    }
    public String getName() { return name; }
    public int getCount() { return count; }
    public int getCapacity() { return songs.length; }
    public boolean add(song s) {
        if (s == null || count == songs.length) return false;
        for (int i = 0; i < count; i++) {
            if (songs[i] == s) return false;
        }
        songs[count++] = s;
        return true;
    }
    public song get(int index) {
        return index < 0 || index >= count ? null : songs[index];
    }
    public song remove(int index) {
        if (index < 0 || index >= count) return null;
        song removed = songs[index];
        for (int i = index; i < count - 1; i++) {
            songs[i] = songs[i + 1];
        }
        songs[--count] = null;
        return removed;
    }
    public boolean moveUp(int index) {
        if (index < 1 || index >= count) return false;
        song temp = songs[index];
        songs[index] = songs[index - 1];
        songs[index - 1] = temp;
        return true;
    }
    public void playAll() {
        for (int i = 0; i < count; i++) songs[i].play();
    }
    public int totalSeconds() {
        int total = 0;
        for (int i = 0; i < count; i++) total += songs[i].getSeconds();
        return total;
    }
    public song mostPlayed() {
        if (count == 0) return null;
        song best = songs[0];
        for (int i = 1; i < count; i++) {
            if (songs[i].getPlays() > best.getPlays()) best = songs[i];
        }
        return best;
    }
    public song[] getSongs() {
        song[] copy = new song[count];
        for (int i = 0; i < count; i++) copy[i] = songs[i];
        return copy;
    }
    @Override
    public String toString() {
        int total = totalSeconds();
        return name + " | " + count + "/" + getCapacity()
                + " | Total time: " + String.format("%d:%02d", total / 60, total % 60);
    }
    public void printReport() {
        System.out.println(toString());
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + songs[i]);
        }
    }
}
