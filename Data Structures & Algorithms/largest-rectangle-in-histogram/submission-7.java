class Solution {
    public int largestRectangleArea(int[] heights) {

        // [0] = Height, [1] = Idx
        Stack<int[]> stack = new Stack<>();

        int max = 0;

        for(int i = 0; i < heights.length; i++) {

            int start = i;

            while(!stack.isEmpty() && stack.peek()[0] > heights[i]) {

                int[] top = stack.pop();

                max = Math.max(max, (i - top[1]) * top[0]);

                start = top[1];
            }

            stack.push(new int[] {heights[i], start});

        }

        for(int[] s : stack) {
            max = Math.max(max, (heights.length - s[1]) * s[0]);
        }

        return max;
        
    }
}
