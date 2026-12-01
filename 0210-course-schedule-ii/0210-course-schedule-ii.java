class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites)
    {
        ArrayList<Integer> []graph = new ArrayList[numCourses];

        for(int i = 0; i < numCourses; i++)
        {
            graph[i] = new ArrayList<>();
        }

        int[] indegree = new int[numCourses];


        for(int i = 0; i < prerequisites.length; i++) 
        {
            int course = prerequisites[i][0];
            int prerequisite = prerequisites[i][1];

            graph[prerequisite].add(course);

            indegree[course]++;
        }

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < numCourses; i++)
        {

            if(indegree[i] == 0) {
                q.add(i);
            }
        }

        int count = 0;
        int []seq = new int[numCourses];

        while(!q.isEmpty()) {

            int curr = q.remove();

            seq[count] = curr;
            count++;
            

            for(int neighbor : graph[curr]) {

                indegree[neighbor]--;

                if(indegree[neighbor] == 0) {
                    q.add(neighbor);
                }
            }
        } 

        if(count != numCourses)
        {
            return new int[0];
        }

        return seq;
    }
}