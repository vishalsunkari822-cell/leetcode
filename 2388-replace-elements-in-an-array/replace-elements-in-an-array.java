class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n=nums.length;
        int m=operations.length;
        // for(int i=0;i<n;i++){
        //     for(int j=0;j<m;j++){
        //         if(operations[j][0]==nums[i]){
        //             nums[i]=operations[j][1];
        //         }
        //     }
        // }
        // return nums;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<n;i++){
            map.put(nums[i],i);
        }
        for(int j=0;j<m;j++){
            int index=map.get(operations[j][0]);
            nums[index]=operations[j][1];
            map.put(nums[index],index);

        }
        return nums;
    }
}