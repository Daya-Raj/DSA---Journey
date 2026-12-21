class Solution {
    int[] parent;
    int[] rank;
    int find(int x){
        while(parent[x]!=x){
            x = parent[parent[x]];
        }
        return x;
    }
    int makeUnion(int x,int y){
        int parX = find(x);
        int parY = find(y);
        if(parX==parY){
            return 0;
        }
        else if(rank[parX]<rank[parY]){
            parent[parX]=parY;
        }
        else if(rank[parY]<rank[parX]){
            parent[parY]=parX;
        }
        else{
            parent[parY]=parX;
            rank[parX]++;
        }
        return 1;
    }
    public int makeConnected(int n, int[][] connections) {
        int edge = connections.length;
        if(edge<n-1)return -1;
        parent = new int[n];
        rank = new int[n];
        for(int i = 0;i<n;i++){
            parent[i]=i;
        }
        int comp = n;
        for(int[] con:connections){
            comp-=makeUnion(con[0],con[1]);
        }
        return comp-1;
    }
}