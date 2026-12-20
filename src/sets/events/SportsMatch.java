package sets.events;

public class SportsMatch extends Event {
    private String homeTeam;
    private String awayTeam;
    private double surcharge;

    public SportsMatch(String code, String title, double price,
                       String home, String away, double surcharge) {
        super(code, title, price);
        setHomeTeam(home);
        setAwayTeam(away);
        setSurcharge(surcharge);
    }

    public void setHomeTeam(String team) {
        if (team == null || team.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid home team");
        }
        homeTeam = team;
    }

    public void setAwayTeam(String team) {
        if (team == null || team.trim().isEmpty()) {
            throw new IllegalArgumentException("Invalid away team");
        }
        awayTeam = team;
    }

    public void setSurcharge(double fee) {
        if (fee < 0) {
            throw new IllegalArgumentException("Invalid surcharge");
        }
        surcharge = fee;
    }

    public String getHomeTeam() {
        return homeTeam;
    }

    public String getAwayTeam() {
        return awayTeam;
    }

    public double getSurcharge() {
        return surcharge;
    }

    public double calculateTicketPrice() {
        return getBasePrice() + surcharge;
    }
}
