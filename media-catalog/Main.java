import catalog.model.Movie;
import catalog.model.Series;

public class Main {
    public static void main(String[] args) {
        Movie godfather = new Movie();
        godfather.setName("The Godfather");
        godfather.setReleaseYear(1972);
        godfather.setDurationInMinutes(175);
        godfather.setDirector("Francis Ford Coppola");

        godfather.printTechnicalSheet();
        System.out.println("Duration: " + godfather.getDurationInMinutes() + " min");

        godfather.rate(8);
        godfather.rate(5);
        godfather.rate(10);
        System.out.println("Total ratings: " + godfather.getRatingCount());
        System.out.printf("Average rating: %.1f%n", godfather.getAverageRating());

        System.out.println();

        Series lost = new Series();
        lost.setName("Lost");
        lost.setReleaseYear(2004);
        lost.setSeasons(6);
        lost.setEpisodesPerSeason(20);
        lost.setMinutesPerEpisode(43);
        lost.setActive(false);

        lost.printTechnicalSheet();
        System.out.println("Binge-watch time: " + lost.getDurationInMinutes() + " min");
    }
}
