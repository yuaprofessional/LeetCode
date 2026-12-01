class Solution {

    public boolean canFinish(int numCourses, int[][] prerequisites) {

        // Step 1: Create adjacency list

        ArrayList<Integer>[] graph = new ArrayList[numCourses];

        for(int i = 0; i < numCourses; i++) {
            graph[i] = new ArrayList<>();
        }

        // Step 2: Calculate indegree

        int[] indegree = new int[numCourses];

        for(int i = 0; i < prerequisites.length; i++) {

            int course = prerequisites[i][0];
            int prerequisite = prerequisites[i][1];

            graph[prerequisite].add(course);

            indegree[course]++;
        }

        // Step 3: Add courses with indegree 0

        Queue<Integer> q = new LinkedList<>();

        for(int i = 0; i < numCourses; i++) {

            if(indegree[i] == 0) {
                q.add(i);
            }
        }

        // Step 4: BFS

        int count = 0;

        while(!q.isEmpty()) {

            int curr = q.remove();

            count++;

            for(int neighbor : graph[curr]) {

                indegree[neighbor]--;

                if(indegree[neighbor] == 0) {
                    q.add(neighbor);
                }
            }
        }

        // Step 5: Check whether all courses are completed

        return count == numCourses;
    }
}