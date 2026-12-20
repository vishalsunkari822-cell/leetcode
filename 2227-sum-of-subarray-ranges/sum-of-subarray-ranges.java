class Solution {
    public long subArrayRanges(int[] nums) {
        int n = nums.length;
        long max =0;
        long min =0;
        long sum=0,diff=0;
        for(int i=0;i<n;i++){
            max=nums[i];
            min=nums[i];
            for(int j=i;j<n;j++){
                if(nums[j]>max){
                    max=nums[j];
                }
                if(nums[j]<min){
                    min=nums[j];
                }
                diff=max-min;
                sum+=diff;

            }
        }
        return sum;
    }
}