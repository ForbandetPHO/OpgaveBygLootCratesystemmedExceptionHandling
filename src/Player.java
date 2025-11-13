public class Player {
    private String username;
    private int credits;


    //Constructor
    public Player(String username, int credits) {
        this.username = username;
        this.credits = credits;
    }

    //Getters
    public String getUsername() {
        return username;

    }

    public int getCredits() {
        return credits;
    }

    //Setters
    public void setCredits(int credits) {
        this.credits = credits;
    }

    //Print Info
    public String printInfo() {
        return "Username is: " + username + ", and they have: " + credits + " credits.";
    }

    //Paying for Crate
    public void payForCrate(int cost) {
        credits -= cost;
    }

    //Adding Credits
    public String addingCredits(int addedCredits) throws NegativeAmountException {
        if (addedCredits > 0) {
            credits += addedCredits;
            return addedCredits + " credits have been added!" + "\n" + username + " now has " + credits + " credits.";
        } else {
            throw new NegativeAmountException(username + " cannot add a negative amount of credits");
        }
    }
}
