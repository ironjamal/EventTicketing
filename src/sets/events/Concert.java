package sets.events;

public class Concert extends Event {
    private String artist;
    private double stageFee;

    public Concert(String code, String title, double price,
                   String artist, double stageFee) {
        super(code, title, price);
        setArtist(artist);
        setStageFee(stageFee);
    }

    public void setArtist(String artist) {
        if (artist == null || artist.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid artist");
        }
        this.artist = artist;
    }

    public void setStageFee(double fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Invalid stage fee");
        }
        stageFee = fee;
    }

    public String getArtist() {
        return artist;
    }

    public double getStageFee() {
        return stageFee;
    }

    @Override
    public double calculateTicketPrice() {
        return getBasePrice() + stageFee;
    }
}
