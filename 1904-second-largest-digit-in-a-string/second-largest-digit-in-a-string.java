class Solution {
    public int secondHighest(String s) {
        int max = -1;
        int sl = -1;
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            if(ch>='0' && ch<='9'){
                int d = ch -'0';
                if(d>max){
                    sl=max;
                    max = d;
                }
                if(d>sl && d<max){
                    sl= d;
                }
            }
        }
        return sl;
        
    }
}