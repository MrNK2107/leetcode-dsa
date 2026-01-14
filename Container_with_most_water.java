public class Container_with_most_water {

    static class Solution {
        public int maxArea(int[] height) {
            int n = height.length;
            int left = 0, right = n - 1;
            int maxWater = -1;

            while (left < right) {
                int min = (height[left] < height[right]) ? height[left] : height[right];
                maxWater = Math.max(maxWater, min * (right - left));
                if (min == height[left]) left++;
                else right--;
            }
            return maxWater;
        }
    }

    public static void main(String[] args) {
        Solution solution = new Solution();

        int[] height = {1, 8, 6, 2, 5, 4, 8, 3, 7};
        int result = solution.maxArea(height);

        System.out.println("Maximum water container area: " + result);
    }
}
