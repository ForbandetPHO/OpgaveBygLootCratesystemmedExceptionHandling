public class LootCrate {
    //Attributes
    private String rarity;
    private int cost;

    //Constructor
    public LootCrate(String rarity, int cost) {
        this.rarity = rarity;
        this.cost = cost;
    }

    //Getters
    public String getRarity() {
        return rarity;
    }

    public int getCost() {
        return cost;
    }

    public String openCrate(Player player) throws NotEnoughCreditsException {
        switch (getRarity()) {
            case "Common":
                if (player.getCredits() >= cost) {
                    player.payForCrate(cost);
                    return player.getUsername() + " have bought a common crate and gotten a common item";
                } else {
                    throw new NotEnoughCreditsException(player.getUsername() + " can't afford a common crate");
                }
            case "Uncommon":
                if (player.getCredits() >= cost) {
                    player.payForCrate(cost);
                    return player.getUsername() + " have bought an uncommon crate and gotten an uncommon item";
                } else {
                    throw new NotEnoughCreditsException(player.getUsername() + " can't afford a uncommon crate");
                }
            case "Rare":
                if (player.getCredits() >= cost) {
                    player.payForCrate(cost);
                    return player.getUsername() + " have bought a rare crate and gotten a rare item";
                } else {
                    throw new NotEnoughCreditsException(player.getUsername() + " can't afford a rare crate");
                }
            case "Epic":
                if (player.getCredits() >= cost) {
                    player.payForCrate(cost);
                    return player.getUsername() + " have bought an epic crate and gotten an epic item";
                } else {
                    throw new NotEnoughCreditsException(player.getUsername() + " can't afford a epic crate");
                }
            case "Legendary":
                if (player.getCredits() >= cost) {
                    player.payForCrate(cost);
                    return player.getUsername() + " have bought a legendary crate and gotten a legendary item!";


                } else {
                    throw new NotEnoughCreditsException(player.getUsername() + " can't afford a legendary crate");
                }

            default:
                    return "How did you get here?";
        }
    }

}
