class Solution {
    public int[] twoSum(int[] nums, int target) {
        // Key = the number, Value = its index in the array
        HashMap<Integer, Integer> map = new HashMap<>();
        
        for (int i = 0; i < nums.length; i++) {
            int diff = target - nums[i];
            
    // Check if the matching number is already in the map
            if (map.containsKey(diff)) {
    // Return the stored index and the current index
                return new int[] { map.get(diff), i };
            } else {
                // Store the current number and its index
                map.put(nums[i], i);
            }
        }
        
        return null; 
    }
}
