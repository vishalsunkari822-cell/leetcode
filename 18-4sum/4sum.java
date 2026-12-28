class Solution {
    public List<List<Integer>> fourSum(int[] nums, int target) {
         List<List<Integer>> list = new ArrayList<>();
        Arrays.sort(nums);
        for(int l=0;l<nums.length;l++){
            if(l>0 && nums[l]==nums[l-1])continue;
            for(int i=l+1;i<nums.length;i++){
                int j = i+1;
                int k= nums.length-1;
                if(i>l+1 && nums[i]==nums[i-1])continue;
                while(j<k){
                    long sum =(long)nums[l]+nums[i]+nums[j]+nums[k];
                    if(sum<target){
                        j++;
                    }
                    else if(sum>target){
                        k--;
                    }
                    else{
                        ArrayList<Integer> lis = new ArrayList<>();
                        lis.add(nums[l]);
                        lis.add(nums[i]);
                        lis.add(nums[j]);
                        lis.add(nums[k]);
                        while(j<k && nums[j]==nums[j+1])j++;
                        while(j<k && nums[k]==nums[k-1])k--;
                        list.add(lis);
                        j++;
                        k--;
                    }
                }
            
            }
        }
        return list;
        
    }
}