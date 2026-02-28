// Problem: Two Sum
// Difficulty: Easy
// Topic: Arrays, HashMap


class Solution {
    public int[] twoSum(int[] nums, int target) {
         // Create a map to store numbers and their indices
        HashMap<Integer, Integer> numMap = new HashMap<>();
        
        // Iterate through the array
        for (int i = 0; i < nums.length; i++) {
            // Calculate the complement (target - nums[i])
            int complement = target - nums[i];
            
            // If the complement exists in the map, return the indices
            if (numMap.containsKey(complement)) {
                return new int[] {numMap.get(complement), i};
            }
            
            // Otherwise, store the current number and its index in the map
            numMap.put(nums[i], i);
        }
        
        // Return an empty array if no solution is found (though the problem guarantees a solution)
        return new int[] {};
        
    }
}