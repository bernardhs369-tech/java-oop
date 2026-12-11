package catalog.model;

public class Movie extends Title {
    private String director;

    public String getDirector() {
        return director;
    }

    public void setDirector(String director) {
        this.director = director;
    }

    @Override
    public void printTechnicalSheet() {
        super.printTechnicalSheet();
        System.out.println("Director: " + director);
    }
}
