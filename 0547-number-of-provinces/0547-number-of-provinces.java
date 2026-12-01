class Solution {
    public int findCircleNum(int[][] isConnected) 
    {
        ArrayList<Integer> []graph = new ArrayList[isConnected[0].length];

        for(int i =  0 ; i < isConnected[0].length ; i++)
        {
            graph[i] = new ArrayList<>();
        }

        for(int i = 0 ; i < isConnected.length ; i++)
        {
            for(int j = 0 ; j < isConnected[0].length ; j++)
            {
                if(i != j)
                {
                    if(isConnected[i][j] == 1)
                    {
                        graph[i].add(j);
                    }
                }
            }
        }    

        int province = 0;
        boolean []vis = new boolean[isConnected[0].length];
        for(int i = 0 ; i < isConnected[0].length ; i++)
        {
            if(!vis[i])
            {
                dfs(vis,i,graph);
                province++;
            }
        }

        return province;

    }

    public void dfs(boolean []vis , int curr ,ArrayList<Integer> []graph)
    {
        vis[curr] = true;
        for(int i = 0 ; i < graph[curr].size() ; i++)
        {
            int neigh = graph[curr].get(i);
            if(!vis[neigh])
            {
                dfs(vis,neigh,graph);
            }
        }
    }
}