package DSAPractice;

public class findMin {
    public int findMinimum(int[] nums){
        if(nums == null || nums.length == 0){
            return 0;
        } 
        int min = nums[0];
        for(int i=0; i<nums.length; i++){
            if(nums[i] < min){
                min = nums[i];
            }
        }
        return min;
    }
    public static void main(String[] args) {
        findMin onj = new findMin();
        int[] nums = {3,4,5,1,2};
        int min = onj.findMinimum(nums);
        System.out.println(min);
    }
}
