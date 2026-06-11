// return indices of the two numbers such that they add up to target


/* 

notes: og solution only returned solution after it finished
iterating through the whole array where as the second solution
immediately returns (after break;) which gives us a more efficient
runtime. 
*/

import java.util.HashMap;
import java.util.Map;

class twoSum {
    public int[] twoSum(int[] nums, int target) {
    Map<Integer, Integer> seen = new HashMap<>();
        int[] arr = new int[2];

        for (int i = 0; i < nums.length; i++) {
            int comp = target - nums[i];

            if (seen.containsKey(comp)) {
               arr[0] = seen.get(comp);
               arr[1] = i;
               break; 
            } else {
                seen.put(nums[i], i);
            }
        }
        return arr;
    }
}