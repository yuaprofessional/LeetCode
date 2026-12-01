class Solution {
    public int numIslands(char[][] grid)
    {
        boolean [][]vis = new boolean[grid.length][grid[0].length];
        int count = 0;
        for(int i = 0 ; i < grid.length ; i++)
        {
            for(int j = 0 ; j < grid[0].length ; j++)
            {
                if(grid[i][j] == '1')
                {
                    if(!vis[i][j])
                    {
                        helper(i,j,grid,vis);
                        count++;
                    }
                }
            }
        } 
        return count;   
    }

    public void helper(int row , int col , char[][] grid , boolean [][]vis)
    {
        if(row < 0 || col < 0 || row >= grid.length || col >= grid[0].length || grid[row][col] == '0' || vis[row][col] == true)
        {
            return;
        }

        vis[row][col] = true;

        //up
        helper(row - 1 , col , grid , vis);

        //down
        helper(row + 1 , col , grid , vis);

        //left
        helper(row , col - 1 , grid , vis);

        //right
        helper(row , col + 1 , grid , vis);
        
    }
}