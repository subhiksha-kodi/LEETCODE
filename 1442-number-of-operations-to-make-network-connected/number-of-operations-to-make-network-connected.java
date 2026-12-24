class Solution {
    public static int findParent(int node, int[] parent){
        if (node==parent[node]){
            return node;
        }
        return parent[node]=findParent(parent[node],parent);
    }
    public static void union(int pu, int pv, int[] parent, int[] rank){
        if (rank[pu]<rank[pv]){
            parent[pu]=pv;
        }
        else if (rank[pv]<rank[pu]){
            parent[pv]=pu;
        }
        else{
            parent[pu]=pv;
            rank[pv]++;
        }
    }
    public int makeConnected(int n, int[][] connections) {
        int[] rank=new int[n];
        int[] parent=new int[n];

        for (int i=0;i<n;i++) parent[i]=i;

        int extra=0;

        for (int[] edge: connections){
            int u=edge[0];
            int v=edge[1];
            int pu=findParent(u,parent);
            int pv=findParent(v,parent);
            if (pu==pv){
                extra++;
            }
            else{
                union(pu,pv,parent,rank);
            }
        }

        int components=0;
        for (int i=0;i<n;i++){
            if (parent[i]==i){
                components++;
            }
        }
        if (extra>=components-1){
            return components-1;
        }
        else{
            return -1;
        }
    }
}