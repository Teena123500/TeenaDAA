import java.util.Stack;

public class MaxRectangleSimple 
{
    public static void main(String[] args) 
    {
        int[][] matrix = 
        {
            {1,0,1,0,0},
            {1,0,1,1,1},
            {1,1,1,1,1},
            {1,0,0,1,0}
        };

        int rows = matrix.length;
        int cols = matrix[0].length;
        int[] height = new int[cols];
        int maxArea = 0;

        for (int i = 0; i < rows; i++) 
        {
            
            for (int j = 0; j < cols; j++) 
            {
                height[j] = (matrix[i][j] == 0) ? 0 : height[j] + 1;
            }
       
            maxArea = Math.max(maxArea, largestRectangle(height));
        }

        System.out.println("Maximum Rectangle Area: " + maxArea);
    }

  
    private static int largestRectangle(int[] h) 
    {
        Stack<Integer> st = new Stack<>();
        int max = 0;

        for (int i = 0; i <= h.length; i++) 
        {
            int height = (i == h.length) ? 0 : h[i];
            while (!st.isEmpty() && height < h[st.peek()]) 
            {
                int ht = h[st.pop()];
                int width = st.isEmpty() ? i : i - st.peek() - 1;
                max = Math.max(max, ht * width);
            }
            st.push(i);
        }
        return max;
    }
}
