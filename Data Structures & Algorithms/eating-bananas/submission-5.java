class Solution {
    public int minEatingSpeed(int[] piles, int h) {

        int left = 1;
        int right = 0;

        // Find the largest pile
        for (int pile : piles) {
            right = Math.max(right, pile);
        }

        int answer = right;

        while (left <= right) {

            int mid = left + (right - left) / 2;

            long totalHours = 0;

            // Calculate hours at current speed
            for (int pile : piles) {
                totalHours += (long) Math.ceil(
                    (double) pile / mid
                );
            }

            if (totalHours <= h) {
                answer = mid;
                right = mid - 1;
            } else {
                left = mid + 1;
            }
        }

        return answer;
    }
}