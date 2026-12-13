class Solution {
    public String reverseWords(String s) {
        String result ="";
        String[] arr = s.split("\\s+");
        for(int i=arr.length-1;i>=0;i--){
            result=result+arr[i]+" ";
        }
        result = result.trim();
        return result;

        
    }
}