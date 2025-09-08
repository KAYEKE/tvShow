public class Series {
    private String seriesId;
    private String seriesName;
    private int seriesAge;
    private int numberOfEpisodes;

    public Series(String seriesId, String seriesName, int seriesAge, int numberOfEpisodes) {
        this.seriesId = seriesId;
        this.seriesName = seriesName;
        this.seriesAge = seriesAge;
        this.numberOfEpisodes = numberOfEpisodes;
    }

    public String getSeriesId() { return seriesId; }
    public String getSeriesName() { return seriesName; }
    public int getSeriesAge() { return seriesAge; }
    public int getNumberOfEpisodes() { return numberOfEpisodes; }

    public void setSeriesAge(int seriesAge) { this.seriesAge = seriesAge; }

    @Override
    public String toString() {
        return "SERIES ID: " + seriesId + "\n" +
                "SERIES NAME: " + seriesName + "\n" +
                "SERIES AGE RESTRICTION: " + seriesAge + "\n" +
                "NUMBER OF EPISODES: " + numberOfEpisodes + "\n";
    }
}
