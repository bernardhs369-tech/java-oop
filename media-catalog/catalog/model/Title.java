package catalog.model;

public class Title {
    private String name;
    private int releaseYear;
    private boolean includedInPlan;
    private double ratingSum;
    private int ratingCount;
    private int durationInMinutes;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name cannot be empty.");
        }
        this.name = name;
    }

    public int getReleaseYear() {
        return releaseYear;
    }

    public void setReleaseYear(int releaseYear) {
        if (releaseYear < 1888) {
            throw new IllegalArgumentException("Invalid release year: " + releaseYear);
        }
        this.releaseYear = releaseYear;
    }

    public boolean isIncludedInPlan() {
        return includedInPlan;
    }

    public void setIncludedInPlan(boolean includedInPlan) {
        this.includedInPlan = includedInPlan;
    }

    public int getDurationInMinutes() {
        return durationInMinutes;
    }

    public void setDurationInMinutes(int durationInMinutes) {
        if (durationInMinutes <= 0) {
            throw new IllegalArgumentException("Duration must be greater than zero.");
        }
        this.durationInMinutes = durationInMinutes;
    }

    public int getRatingCount() {
        return ratingCount;
    }

    public void rate(double grade) {
        if (grade < 0 || grade > 10) {
            throw new IllegalArgumentException("Grade must be between 0 and 10.");
        }
        ratingSum += grade;
        ratingCount++;
    }

    public double getAverageRating() {
        if (ratingCount == 0) {
            return 0;
        }
        return ratingSum / ratingCount;
    }

    public void printTechnicalSheet() {
        System.out.println("Title: " + name);
        System.out.println("Release year: " + releaseYear);
    }
}
