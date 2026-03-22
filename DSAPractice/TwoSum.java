package DSAPractice;

import java.util.HashMap;

public class TwoSum {
    class solution{
        public int[] twosum(int[] nums, int target){
            HashMap<Integer,Integer> map = new HashMap<>();

            for(int i=0; i<nums.length; i++){
                int need = target - nums[i];

                if(map.containsKey(need)){
                    return new int[]{map.get(need), i};
                }
                map.put(nums[i], i);
            }
            return new int[]{};
        }
    }
}
