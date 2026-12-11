// class Solution {
//     public int smallestRangeI(int[] nums, int k) {

//         int min = Integer.MAX_VALUE;
//         int max = Integer.MIN_VALUE;

//         for(int i = 0; i < nums.length; i++) {

//             min = Math.min(min, nums[i]);
//             max = Math.max(max, nums[i]);

//         }

//         return Math.max(0, max - min - 2*k);
//     }
// }
class Solution {
    public int smallestRangeI(int[] nums, int k) {
        int n= nums.length;
        Arrays.sort(nums);
        return Math.max(0,nums[n-1]-nums[0]-2*k);
        
    }
}