public class Solution {
    public int[] twoSum(int[] nums, int target) {

        // Create a notebook to remember numbers and their positions
        Map<Integer, Integer> numberToIndex = new HashMap<>();

        // Visit every number in the array
        for (int i = 0; i < nums.length; i++) {

            // Get the number we are currently visiting
            int currentNumber = nums[i];

            // Calculate which other number we need
            int neededNumber = target - currentNumber;

            // Have we already visited the needed number?
            if (numberToIndex.containsKey(neededNumber)) {

                // Yes! Return the positions of both numbers
                return new int[]{numberToIndex.get(neededNumber), i};
            }

            // Otherwise, remember this number and its position
            numberToIndex.put(currentNumber, i);
        }

        // If no pair is found, return an empty array
        return new int[0];
    }
}