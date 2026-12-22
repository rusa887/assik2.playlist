public class artist {
    private final String name;
    private final String genre;
    private final int debutYear;

    public artist(String name, String genre, int debutYear) {
        this.name = name == null || name.isBlank() ? "Unknown artist" : name;
        this.genre = genre == null || genre.isBlank() ? "other" : genre;
        this.debutYear = debutYear >= 1900 && debutYear <= 2026 ? debutYear : 0;
    }
    public String getName() { return name; }
    public String getGenre() { return genre; }
    public int getDebutYear() { return debutYear; }
    public boolean isActiveIn(int year) {
        return debutYear != 0 && year >= debutYear;
    }
    @Override
    public String toString() {
        return debutYear == 0 ? name + " (" + genre + ")" :
                name + " (" + genre + ", since " + debutYear + ")";
    }
}
