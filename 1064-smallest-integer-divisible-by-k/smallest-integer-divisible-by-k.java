class Solution {
    public int smallestRepunitDivByK(int k) {
        // long num=1;
        long remainder =0;
        for(int i=1;i<=k;i++){
        //     if(num%k==0){
        //         return i;
        //     }
        //     num=num*10 + 1;
            remainder=(remainder*10 + 1)%k;
            if(remainder==0){
                return i;
            }
        }
      return -1;
        
    }
}