import java.util.*;

public class matrices{
    public static void main(String[] args) {

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        // Rotating of a matrix by 90 deg clockwise
        int n = matrix.length;
            // transpose
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
            // reverse each row
        for (int i = 0; i < n; i++) {
            int left = 0, right = n - 1;
            while (left < right) {
                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;
                left++;
                right--;
            }
        }


        // Rotation of a matrix by 90 deg anti-clockwise
            // Transpose
        for (int i = 0; i < n; i++) {
            for (int j = i; j < n; j++) {
                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }
            // Reverse each column
        for (int j = 0; j < n; j++) {
            int top = 0, bottom = n - 1;
            while (top < bottom) {
                int temp = matrix[top][j];
                matrix[top][j] = matrix[bottom][j];
                matrix[bottom][j] = temp;
                top++;
                bottom--;
            }
        }
        
        // copying a matrix into another matrix
        // int[][] B = new int[A.length][A[0].length];

        // for (int i = 0; i < A.length; i++) {
           // System.arraycopy(A[i], 0, B[i], 0, A[0].length);
        //}
        // int b=6;
        // System.out.println(b);

        // sorting of matrix based on first column
        int[][] arr = {
            {3, 10},
            {1, 20},
            {2, 15}
        };
        Arrays.sort(arr, (a, b) -> a[0] - b[0]);

        // list of lists to matrix
        List<int[]> list=new ArrayList<>();
        list.add(new int[]{1,2,3,4});
        list.add(new int[]{1,2,3});
        list.toArray(new int[list.size()][]);
    }
}