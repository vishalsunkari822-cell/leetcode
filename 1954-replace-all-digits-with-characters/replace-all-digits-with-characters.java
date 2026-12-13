class Solution {
    public String replaceDigits(String s) {
        StringBuilder sb = new StringBuilder(s);
        for(int i=1;i<sb.length();i=i+2){
            char ch = sb.charAt(i-1);
            int num = sb.charAt(i)-'0';
            char result = (char)(ch+num);
            sb.setCharAt(i,result);

        }
        return sb.toString();
        
    }
}