package DSAPractice;

public class missingNumber {
      public int missingNumber(int[] nums) {
        int n = nums.length;
        int actualSum = 0;
        int expectedSum = n * (n+1)/2;

        for(int num : nums){
            actualSum += num;
        }
        return expectedSum - actualSum;

    }
    public static void main(String[] args) {
        missingNumber obj = new missingNumber();
        int[] nums = {3,0,1};
        int missingNum = obj.missingNumber(nums);
        System.out.println("The missing number is: " + missingNum);
    }
}
