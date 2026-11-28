class Solution {
    public int maximumSaleItems(int[][] items, int budget) {

        int n = items.length;
        int maxFactor = 0;
        long minPrice = Long.MAX_VALUE;

        for (int[] item : items) {
            maxFactor = Math.max(maxFactor, item[0]);
            minPrice = Math.min(minPrice, item[1]);
        }

        int[] freq = new int[maxFactor + 1];

        for (int[] item : items) {
            freq[item[0]]++;
        }

        int[] total = new int[maxFactor + 1];

        for (int i = 1; i <= maxFactor; i++) {
            for (int j = i; j <= maxFactor; j += i) {
                total[i] += freq[j];
            }
        }

        Arrays.sort(items, (a, b) ->
            Integer.compare(a[1], b[1])
        );

        long remaining = budget;
        long answer = 0;

        for (int[] item : items) {

            int factor = item[0];
            int price = item[1];

            if (price >= 2 * minPrice) {
                break;
            }

            int gain = total[factor] - 1;

            if (gain <= 0) {
                continue;
            }

            long count = Math.min(gain, remaining / price);

            answer += count * 2;
            remaining -= count * price;
        }

        answer += remaining / minPrice;

        return (int) answer;
    }
}
