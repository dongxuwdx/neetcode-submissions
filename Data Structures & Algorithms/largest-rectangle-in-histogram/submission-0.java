class Solution {
    public int largestRectangleArea(int[] heights) {
        int n = heights.length;

        int[] newHeights = new int[n + 2];
        System.arraycopy(heights, 0, newHeights, 1, n);

        Stack<Integer> stack = new Stack<>();

        int maxArea = 0;
        stack.push(0);

        for(int i = 1;i<=n+1;i++){
            while(newHeights[i]<newHeights[stack.peek()]){
                int height = newHeights[stack.pop()];
                int width = i - stack.peek() - 1;
                maxArea = Math.max(maxArea, height*width);
            }
            stack.push(i);
        }

        return maxArea;
    }
}
