public class Movie {
    String title;
    String genre;
    int duration; // minutes
    String showTime;

    public Movie(String title, String genre, int duration, String showTime) {
        this.title = title;
        this.genre = genre;
        this.duration = duration;
        this.showTime = showTime;
    }

    @Override
    public String toString() {
        return String.format("%s  %s  %d  %s", title, genre, duration, showTime);
    }
}