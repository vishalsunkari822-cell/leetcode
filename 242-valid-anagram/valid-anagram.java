class Solution {
    public boolean isAnagram(String s, String t) {
        char[] as = s.toCharArray();
        // int[] c =new int[256];
        // int[] c1 =new int[256];
        char[] at= t.toCharArray();
        // for(int i=0;i<as.length;i++){
        //     c[as[i]]++;
        // }
        // for(int i=0;i<at.length;i++){
        //     c1[at[i]]++;
        // }
        // for(int i=0;i<256;i++){
        //     if(c[i]!=c1[i]){
        //         return false;
        //     }
        // }
        // return true;
        // StringBuilder sb = new StringBuilder();
        Arrays.sort(as);
        Arrays.sort(at);
        return Arrays.equals(as,at);

    }
}