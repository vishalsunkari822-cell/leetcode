class Solution {
    public String kthDistinct(String[] arr, int k) {
        HashMap<String,Integer> map = new HashMap<>();
        for(int i=0;i<arr.length;i++){
            String s = arr[i];
            if(map.containsKey(s)){
                map.put(s,map.get(s)+1);
            }
            else
                map.put(s,1);

        }
        int j=0;
        for(int i=0;i<arr.length && j<k;i++){
              int a= map.get(arr[i]);
              if(a==1){
                j++;
                if(j==k){
                    return arr[i];
                }
              }
        }
       return "";
        
    }
}