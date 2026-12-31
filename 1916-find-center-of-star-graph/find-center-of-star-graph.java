class Solution {
    public int findCenter(int[][] edges) {
        
        for(int i=0;i<edges.length;i++){
            int start = edges[i][0];
            int end = edges[i][1];
            int c1 = 0; 
            int c2 =0;
            for(int j=i+1;j<edges.length;j++){
                if(edges[j][0]==start || edges[j][1]==start){
                    c1++;

                }
                else{
                    c2++;
                }
            }
            if(c2>c1)
                return end;
            else
                return start;

        }
        return 0;
        //========================================================================
        // if(edges[0][0] == edges[1][0] || edges[0][0] == edges[1][1]){
        //     return edges[0][0];
        // }
        // else{
        //     return edges[0][1];
        // }

        
    }
}