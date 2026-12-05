class Solution {
    public String resultingString(String s) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            int n=sb.length();
            if(n>0 && (Math.abs(sb.charAt(n-1)-ch)==1 || Math.abs(sb.charAt(n-1)-ch)==25) )
            {
                sb.deleteCharAt(n-1);
            }
            else{
                sb.append(ch);
            }
        }
        return sb.toString();
    }
}