// class Solution {
//     public int[] intersection(int[] nums1, int[] nums2) {
//         int i=0;
//         int j=0;
//         ArrayList<Integer> list = new ArrayList<>();
//         Arrays.sort(nums1);
//         Arrays.sort(nums2);
//         while(i<nums1.length&&j<nums2.length){
//             if(nums1[i]<nums2[j]){
//                 i++;
//             }
//             else if(nums2[j]<nums1[i]){
//                 j++;
//             }
//             else{
//                 if(list.isEmpty()|| list.get(list.size()-1)!=nums1[i])
//                 {
//                     list.add(nums1[i]);
//                 }
//                 i++;
//                 j++;
//             }

//         }
//         return list.stream().mapToInt(Integer::intValue).toArray();

//     }
// }
class Solution {
    public int[] intersection(int[] nums1, int[] nums2) {
        ArrayList<Integer> ans=new ArrayList<>();
        HashMap<Integer,Integer> map=new HashMap<>();
        for(int i=0;i<nums1.length;i++){
            map.put(nums1[i],i);
        }
        for(int i=0;i<nums2.length;i++){
            if(map.containsKey(nums2[i])){
                ans.add(nums2[i]);
                map.remove(nums2[i]);
            }
        }
        int [] result=new int[ans.size()];
        for(int i=0;i<ans.size();i++){
            result[i]=ans.get(i);
        }
        return result;
    }
}