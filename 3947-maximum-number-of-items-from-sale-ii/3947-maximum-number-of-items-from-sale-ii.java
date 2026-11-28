class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        int[] freq = new int[n + 1];
        int minPrice = Integer.MAX_VALUE;

        for (int[] item : items) {
            freq[item[0]]++;
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] divisible = new int[n + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = i; j <= n; j += i) {
                divisible[i] += freq[j];
            }
        }

        java.util.TreeMap<Integer, Long> map = new java.util.TreeMap<>();

        for (int[] item : items) {
            int factor = item[0];
            int price = item[1];

            if (price >= 2L * minPrice) {
                continue;
            }

            int gain = divisible[factor] - 1;

            if (gain > 0) {
                map.put(price, map.getOrDefault(price, 0L) + gain);
            }
        }

        long ans = 0;
        long remaining = budget;

        for (var entry : map.entrySet()) {
            int price = entry.getKey();
            long count = entry.getValue();

            long buy = Math.min(count, remaining / price);

            remaining -= buy * price;
            ans += buy * 2;
        }

        ans += remaining / minPrice;

        return (int) ans;
    }
}