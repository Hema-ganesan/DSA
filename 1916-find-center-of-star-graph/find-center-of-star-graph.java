class Solution {
    public int findCenter(int[][] edges) {
        int n=edges.length;
        HashMap<Integer,Integer> map=new HashMap<>();
        for (int i=0;i<edges.length;i++){
            for (int j=0;j<edges[i].length;j++){
                int num=edges[i][j];
                map.put(num,map.getOrDefault(num,0)+1);
            }
        }
        int maxFreq=0;
        int ans=0;
        for(int key:map.keySet()){
            if(map.get(key)>maxFreq){
            maxFreq=map.get(key);
            ans=key;
        }
    }
    return ans;
    }
}