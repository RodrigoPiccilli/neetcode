class Solution {
    public int largestRectangleArea(int[] heights) {

        // [0] Idx, [1] Height
        Stack<int[]> stack = new Stack<>();

        int maxArea = 0;

        for(int i = 0; i < heights.length; i++) {

            int start = i;

            while(!stack.isEmpty() && stack.peek()[1] > heights[i]) {

                int[] constraint = stack.pop();
                maxArea = Math.max(maxArea, (i - constraint[0]) * constraint[1]);
                start = constraint[0];
            }

            stack.push(new int[]{start, heights[i]});

        }

        for(int[] bar : stack) {
            maxArea = Math.max(maxArea, (heights.length - bar[0]) * bar[1]);
        }

        return maxArea;


        
    }
}
