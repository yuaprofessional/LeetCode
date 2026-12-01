import java.util.*;

class Solution {

    public boolean validPath(int n, int[][] edges, int source, int destination)
    {
        ArrayList<Integer>[] graph = new ArrayList[n];

        // Initialize graph
        for(int i = 0; i < n; i++)
        {
            graph[i] = new ArrayList<>();
        }

        // Create undirected graph
        for(int i = 0; i < edges.length; i++)
        {
            int u = edges[i][0];
            int v = edges[i][1];

            graph[u].add(v);
            graph[v].add(u);
        }

        boolean[] vis = new boolean[n];

        return dfs(graph, source, destination, vis);
    }

    public boolean dfs(ArrayList<Integer>[] graph, int curr, int destination, boolean[] vis)
    {
        if(curr == destination)
        {
            return true;
        }

        vis[curr] = true;

        for(int i = 0; i < graph[curr].size(); i++)
        {
            int neighbor = graph[curr].get(i);

            if(!vis[neighbor])
            {
                if(dfs(graph, neighbor, destination, vis))
                {
                    return true;
                }
            }
        }

        return false;
    }
}