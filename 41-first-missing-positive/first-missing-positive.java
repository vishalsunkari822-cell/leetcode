// class Solution {
//     public int firstMissingPositive(int[] nums) {
//         int n = nums.length;
//         int i=0;
//         int k=1;
//         Arrays.sort(nums);
//         while(i<n){
//             if(nums[i]<=0){
//                 i++;
//                 continue;
//             }
//             if(nums[i]<k){
//                 i++;
//                 continue;
//             }
//             if(nums[i]==k){
//                 i++;
//                 k++;
//             }
//             else{
//                 return k;
//             }

//         }

//         return k;
//     }
// }
class Solution {
    public int firstMissingPositive(int[] nums) {
        int n = nums.length;

        boolean[] hash = new boolean[n + 1];


        for (int i = 0; i < n; i++) {
            if (nums[i] > 0 && nums[i] <= n) {
                hash[nums[i]] = true;
            }
        }

   
        for (int i = 1; i <= n; i++) {
            if (!hash[i]) {
                return i;
            }
        }

        return n + 1;
    }
}