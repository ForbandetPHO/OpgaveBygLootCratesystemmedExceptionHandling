public class LootCrateSystem {
    public static void main(String[] args) {

        Player player1 = new Player("Legend12", 9072);
        Player player2 = new Player("Delago", 6193);
        Player player3 = new Player("BOB69", 1040);
        Player player4 = new Player("RobinHood007", 201);

        LootCrate crate1 = new LootCrate("Common", 100);
        LootCrate crate2 = new LootCrate("Uncommon", 175);
        LootCrate crate3 = new LootCrate("Rare", 250);
        LootCrate crate4 = new LootCrate("Epic", 500);
        LootCrate crate5 = new LootCrate("Legendary", 2000);

        //Success
        System.out.println("Player buys crate and succeeds:");

        System.out.println(player1.printInfo());

        try {
            System.out.println(crate5.openCrate(player1));
        } catch (NotEnoughCreditsException e) {
            System.out.println(e.getMessage());
        }

        System.out.println(player1.printInfo());


        //Failure
        System.out.println("\nPlayer buys crate and fails:");
        System.out.println(player4.printInfo());
        try {
            System.out.println(crate5.openCrate(player4));
        } catch (NotEnoughCreditsException nece) {
            System.out.println(nece.getMessage());
        }

        System.out.println(player4.printInfo());


        //Adding credits but fails

        System.out.println("\nPlayer tries to add negative amount:");

        try {
            System.out.println(player3.addingCredits(-50));
        } catch (NegativeAmountException nae) {
            System.out.println(nae.getMessage());
        }

        //Crate opened by not existing player

        /**
         * Enten har vi bare ikke forstået hvad du mener med "En crate åbnes for en spiller, der ikke findes"
         * Måske giver det ikke mening for måden vi har læst/forstået/løst opgaven
         * Eller potentielt begge dele, men vi har i hvert fald ikke lavet det sidste scenarie
         *
         * mvh. Console.log('Team')
         */
    }
}
