public class Pokemon {
    public static void main(String[] args) {
        String pokemon1 = "Pikachu"; // This datatype is String (Characters)
        String pokemon2 = "Bulbasaur"; // This datatype is String (Characters)
        String pokemon3 = "Charizard"; // This datatype is String (Characters)
        String pokemon4 = "Squirtle"; // This datatype is String (Characters)
        int pokemon1wins = 100; // This datatype is int (Whole number)
        int pokemon1losses = 25; // This datatype is int (Whole number)
        int pokemon2wins = 25; // This datatype is int (Whole number)
        int pokemon2losses = 5; // This datatype is int (Whole number)
        int pokemon3wins = 1000; // This datatype is int (Whole number)
        int pokemon3losses = 100; // This datatype is int (Whole number)
        int pokemon4wins = 298; // This datatype is int (Whole number)
        int pokemon4losses = 29; // This datatype is int (Whole number)
        // This is using the traditional System.out.println method to print the records
        // of each Pokemon
        System.out.println(pokemon1 + "'s record:" + "\n" + "  - " + pokemon1wins + " wins" + "\n" + "  - "
                + pokemon1losses + " losses"
                + "\n" + "  - win-loss ratio of " + (pokemon1wins / (double) pokemon1losses));
        System.out.println(pokemon2 + "'s record:" + "\n" + "  - " + pokemon2wins + " wins" + "\n" + "  - "
                + pokemon2losses + " losses"
                + "\n" + "  - win-loss ratio of " + (pokemon2wins / (double) pokemon2losses));
        System.out.println(pokemon3 + "'s record:" + "\n" + "  - " + pokemon3wins + " wins" + "\n" + "  - "
                + pokemon3losses + " losses"
                + "\n" + "  - win-loss ratio of " + (pokemon3wins / (double) pokemon3losses));

        // This is using StringBuilder to print the records of each Pokemon
        StringBuilder output = new StringBuilder();
        output.append(pokemon4).append("'s record:\n")
                .append("  - ").append(pokemon4wins).append(" wins\n") // Basically the same as System.out.println but
                                                                       // using StringBuilder to build the string before
                                                                       // printing it
                .append("  - ").append(pokemon4losses).append(" losses\n")
                .append("  - win-loss ratio of ").append(pokemon4wins / (double) pokemon4losses);
        System.out.println(output);
    }

}
