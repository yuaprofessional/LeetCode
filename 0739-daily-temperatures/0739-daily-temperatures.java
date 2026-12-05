
import java.util.Stack;

class Solution {

    public int[] dailyTemperatures(int[] temperatures) {

        int n = temperatures.length;

        int[] answer = new int[n];

        Stack<Integer> stack = new Stack<>();

        int i = 0;

        while (i < n) {

            // Check whether stack is empty
            while (!stack.isEmpty()) {

                int previousIndex = stack.peek();

                // Check whether current temperature is warmer
                if (temperatures[i] > temperatures[previousIndex]) {

                    // Remove the previous index
                    stack.pop();

                    // Calculate waiting days
                    answer[previousIndex] = i - previousIndex;

                } else {

                    break;
                }
            }

            // Store the current index
            stack.push(i);

            i++;
        }

        return answer;
    }
}
