class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;
    int max = 0;
    Deque<Integer> stack = new ArrayDeque<>();   

    for (int i = 0; i <= n; i++) {
        int h = (i == n) ? 0 : heights[i];       

        while (!stack.isEmpty() && h < heights[stack.peek()]) {
            int height = heights[stack.pop()];              
            int left = stack.isEmpty() ? -1 : stack.peek();  
            int width = i - left - 1;                        
            max = Math.max(max, height * width);
        }
        stack.push(i);
    }
    return max;
    }
}
