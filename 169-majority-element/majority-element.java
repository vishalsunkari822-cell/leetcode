class Solution {
    public int majorityElement(int[] nums) {
        // int element =0;
        // int count=0;
        // for(int i=0;i<nums.length;i++){
        //     if(count==0){
        //         element=nums[i];
        //         count=1;
        //     }
        //     else if(nums[i]==element){
        //         count++;
        //     }
        //     else{
        //         count--;
        //     }
        // }
        // return element;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            if(map.containsKey(nums[i])){
                map.put(nums[i],map.get(nums[i])+1);
            }
            else{
                map.put(nums[i],1);
            }
        }
        int min = nums.length/2 +1;
        for(int key:map.keySet()){
            if(map.get(key)>=min){
                return key;
            }
        }
        return 0;

        
    }
}