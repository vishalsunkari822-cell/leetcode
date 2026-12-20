class Solution {
    public boolean isPrefixString(String s, String[] words) {
        StringBuilder sb = new StringBuilder();
        for(int i=0;i<words.length;i++){
            String s1=words[i];
            sb.append(s1);
            if(sb.toString().equals(s)){
                return true;
            }
        }
        return false;

        
    }
}