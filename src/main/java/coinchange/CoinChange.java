package coinchange;

import java.util.Arrays;

public class CoinChange {

    public static int[] makeChange(int[] denominations, int amount) {

        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }

        if (denominations == null || denominations.length == 0) {
            throw new IllegalArgumentException("Denominations cannot be empty");
        }

        int[] coins = Arrays.copyOf(denominations, denominations.length);

        Arrays.sort(coins);

        for (int coin : coins) {
            if (coin <= 0) {
                throw new IllegalArgumentException("Coins must be positive");
            }
        }

        int smallestCoin = coins[0];
        int[] selectedCoins = new int[amount / smallestCoin];
        int count = 0;
        int remaining = amount;

        for (int i = coins.length - 1; i >= 0; i--) {

            while (remaining >= coins[i]) {

                selectedCoins[count] = coins[i];
                count++;

                remaining -= coins[i];
            }
        }

        if (remaining != 0) {
            return null;
        }

        return Arrays.copyOf(selectedCoins, count);
    }


    public static void main(String[] args) {

        System.out.println("GREEDY COIN CHANGE ALGORITHM");

        // Example 1: Greedy finds the optimal solution
        int[] coins1 = {1, 2, 5, 10, 20, 50};
        int amount1 = 87;

        System.out.println("\nExample 1: Amount = " + amount1);

        int[] result1 = makeChange(coins1, amount1);

        System.out.println("Coins selected: " + Arrays.toString(result1));
        System.out.println("Total coins: " + result1.length);

        // Example 2: Greedy does not find the optimal solution
        int[] coins2 = {1, 3, 4};
        int amount2 = 6;

        System.out.println("\nExample 2: Amount = " + amount2);

        int[] result2 = makeChange(coins2, amount2);

        System.out.println("Coins selected: " + Arrays.toString(result2));
        System.out.println("Total coins: " + result2.length);

        System.out.println("Optimal solution: [3, 3]");
        System.out.println("Optimal number of coins: 2");
    }

}
