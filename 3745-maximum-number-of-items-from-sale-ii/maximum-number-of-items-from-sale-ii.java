import java.util.*;

class Solution {
    public int maximumSaleItems(int[][] items, int budget) {
        int n = items.length;

        // ---- 1. For each item i, count items j != i with items[j][0] % items[i][0] == 0
        int maxVal = 0;
        for (int[] it : items) maxVal = Math.max(maxVal, it[0]);

        int[] divArr = null;                       // used when values are small
        Map<Integer, Integer> divMap = null;       // used when values are large

        if (maxVal <= 2_000_000) {
            int[] cnt = new int[maxVal + 1];
            for (int[] it : items) cnt[it[0]]++;
            divArr = new int[maxVal + 1];
            for (int f = 1; f <= maxVal; f++) {
                if (cnt[f] == 0) continue;         // only needed for factors that exist
                int s = 0;
                for (int m = f; m <= maxVal; m += f) s += cnt[m];
                divArr[f] = s;                     // includes the item itself
            }
        } else {
            TreeMap<Integer, Integer> cnt = new TreeMap<>();
            for (int[] it : items) cnt.merge(it[0], 1, Integer::sum);
            divMap = new HashMap<>();
            for (int f : cnt.keySet()) {
                int s = 0;
                for (Map.Entry<Integer, Integer> e : cnt.entrySet()) {
                    if (e.getKey() % f == 0) s += e.getValue();
                }
                divMap.put(f, s);
            }
        }

        // ---- 2. Group special copies by price: price -> number of copies
        long minPrice = Long.MAX_VALUE;
        TreeMap<Long, Long> groups = new TreeMap<>();

        for (int i = 0; i < n; i++) {
            long price = items[i][1];
            minPrice = Math.min(minPrice, price);

            int f = items[i][0];
            int d = (divArr != null) ? divArr[f] : divMap.get(f);
            long free = d - 1;                     // exclude itself

            if (free > 0) groups.merge(price, free, Long::sum);
        }

        // ---- 3. Greedy: take special copies from cheapest price upward
        long remaining = budget;
        long taken = 0;
        long answer = remaining / minPrice;        // only ordinary copies

        for (Map.Entry<Long, Long> e : groups.entrySet()) {
            long p = e.getKey();
            long c = e.getValue();

            // A special copy gives 2 items for p; an ordinary copy gives 1 for minPrice.
            // Once p >= 2 * minPrice, special copies can no longer help.
            if (p / minPrice >= 2) break;

            long t = Math.min(c, remaining / p);
            taken += t;
            remaining -= t * p;

            answer = Math.max(answer, 2 * taken + remaining / minPrice);

            if (t < c) break;                      // budget can't cover this group fully
        }

        return (int) answer;
    }
}