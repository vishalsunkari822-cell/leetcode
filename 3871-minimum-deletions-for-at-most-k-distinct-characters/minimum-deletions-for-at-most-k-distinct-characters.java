class Solution {
    public int minDeletion(String s, int k) {
        int hash[]=new int[26];
        for(int i=0;i<s.length();i++){
            char ch = s.charAt(i);
            hash[ch-'a']++;
        }
        // Arrays.sort(hash);
        int count=0;
        for(int i=0;i<hash.length;i++){
            if(hash[i]>0){
                count++;
            }
        }
        int d = count-k;
        if(d<=0){
            return 0;
        }
        
        Arrays.sort(hash);
        int i=26-count;
        int sum=0;
        for(int j=i;j<i+d;j++){
            sum+=hash[j];
        }
        return sum;


        
    }
}