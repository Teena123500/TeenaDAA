import java.util.Stack;

public class LargestRectangleHistogram 
{
    public static void main(String[] args) 
    {
        int[] heights = {2, 1, 5, 6, 2, 3};
        System.out.println("Largest Rectangle Area: " + largestRectangle(heights));
    }

    public static int largestRectangle(int[] h) 
    {
        Stack<Integer> st = new Stack<>();
        int maxArea = 0;

        for (int i = 0; i <= h.length; i++)
        {
            int height = (i == h.length) ? 0 : h[i];
            while (!st.isEmpty() && height < h[st.peek()]) 
            {
                int ht = h[st.pop()];
                int width = st.isEmpty() ? i : i - st.peek() - 1;
                maxArea = Math.max(maxArea, ht * width);
            }
            st.push(i);
        }
        return maxArea;
    }
}
