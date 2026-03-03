public class Pokemon {
    public static void main(String[] args) {
        String pokemon1 = "Pikachu";
        int wins = 100;
        int losses = 25;
        System.out.println(pokemon1 + "'s record:" + "\n" + "  - " + wins + " wins" + "\n" + "  - " + losses + " losses"
                + "\n" + "  - win-loss ratio of " + (wins / (double) losses));
    }

}
