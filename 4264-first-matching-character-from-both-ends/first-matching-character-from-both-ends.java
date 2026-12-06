class Solution {
    public int firstMatchingIndex(String s) {
        int n = s.length();
        char[] arr = s.toCharArray();
        int k=0;
        for(int i=0;i<arr.length;i++){
            if(arr[i]==arr[n-i-1]){
                return i;
            }

        }
        return -1;
        
    }
}