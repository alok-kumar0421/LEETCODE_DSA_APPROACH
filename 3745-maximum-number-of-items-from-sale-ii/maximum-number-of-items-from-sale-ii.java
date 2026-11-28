import java.util.Arrays;
import java.util.Comparator;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;
        int[] freq = new int[n + 1];
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            if (item[1] < minPrice) {
                minPrice = item[1];
            }
        }

        // Count how many items have a factor divisible by f
        int[] multiplesCount = new int[n + 1];
        for (int f = 1; f <= n; f++) {
            if (freq[f] == 0) continue;
            int sum = 0;
            for (int mult = f; mult <= n; mult += f) {
                sum += freq[mult];
            }
            multiplesCount[f] = sum;
        }

        // Sort items by price ascending so we greedily buy the cheapest 2-for-1 bundles first
        Arrays.sort(items, Comparator.comparingInt(a -> a[1]));

        long remBudget = budget;
        long totalItems = 0;

        for (int[] item : items) {
            int factor = item[0];
            long price = item[1];

            // Buying 1 item + 1 freebie (2 items) is only better than buying 2 cheapest items if price < 2 * minPrice
            if (price >= 2 * minPrice || remBudget < price) {
                break;
            }

            // Max free copies this specific item type i can unlock across other items j != i
            long maxBundles = multiplesCount[factor] - 1;
            if (maxBundles > 0) {
                long buy = Math.min(maxBundles, remBudget / price);
                totalItems += buy * 2;
                remBudget -= buy * price;
            }
        }

        // Spend all remaining budget on single copies of the cheapest item
        totalItems += remBudget / minPrice;

        return (int) totalItems;
    }
}
