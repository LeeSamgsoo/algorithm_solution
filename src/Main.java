import java.util.ArrayList;
public class Main {
    public static void main(String[] args) {
        Solution s = new Solution();
        int [][] triangle = {{7,0, 0,0,0}, {3, 8,0,0,0}, {8, 1, 0,0,0}, {2, 7, 4, 4,0}, {4, 5, 2, 6, 5}};
        int a = s.calc(triangle, 0 ,0);
        System.out.println(String.valueOf(a));
    }
    static class Solution {
        public int calc (int[][] triangle, int depth, int width) {
            int sum = 0;
            if (depth >= triangle.length - 1) {
                return triangle[depth][width];
            }
            sum += Math.max(
                    calc(triangle, depth + 1, width),
                    calc(triangle, depth + 1, width + 1)
            );

            return sum + triangle[depth][width];
        }

        public int[] calc2 (int[][] triangle) {
            int[] arr = new int[triangle.length];
            for (int i = 0; i < triangle.length; i++) {
                for (int j = 0; j < triangle.length; j++) {
                    arr[i] += triangle[j][Math.min(j, i)];
                }
            }
            return arr;
        }
    }
}