class Solution {
    public long maxProduct(int[] nums) {
        int firstMax = -1, secondMax = -1;

        for(int i = 0; i < nums.length; i++){
            if(firstMax <= Math.abs(nums[i])){
                secondMax = firstMax;
                firstMax = Math.abs(nums[i]);
            }
            else if(secondMax < Math.abs(nums[i])){
                secondMax = Math.abs(nums[i]);
            }
        }

        return (long)firstMax * secondMax == 0 ? 0 : (long)firstMax * secondMax * 100_000L;
    }
}