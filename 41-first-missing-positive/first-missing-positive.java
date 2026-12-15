class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;
        int i=0;
        int k=1;
        Arrays.sort(nums);
        while(i<n){
            if(nums[i]<=0){
                i++;
                continue;
            }
            if(nums[i]<k){
                i++;
                continue;
            }
            if(nums[i]==k){
                i++;
                k++;
            }
            else{
                return k;
            }

        }

        return k;
    }
}