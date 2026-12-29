class Solution {
    public int numWaterBottles(int numBottles, int numExchange) {

        int total = numBottles;
        int empty = numBottles;

        while (empty >= numExchange) {

            int full = empty / numExchange;
            int remaining = empty % numExchange;

            total += full;
            empty = remaining + full;
        }

        return total;
    }
}
