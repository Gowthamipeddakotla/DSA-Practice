import java.util.*;

public class Solution {

    public static int[][] Rotate90Degrees(int[][] arr) {

        Transpose(arr);

        // Reverse each row
        for (int i = 0; i < arr.length; i++) {
            int left = 0;
            int right = arr.length - 1;

            while (left < right) {
                int temp = arr[i][left];
                arr[i][left] = arr[i][right];
                arr[i][right] = temp;

                left++;
                right--;
            }
        }

        return arr;
    }

    public static void printRotatedArray(int[][] arr) {
        int n = arr.length;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    public static void swap(int[][] arr, int i, int j) {
        int temp = arr[i][j];
        arr[i][j] = arr[j][i];
        arr[j][i] = temp;
    }

    public static int[][] Transpose(int[][] arr) {

        for (int i = 0; i < arr.length; i++) {

            // IMPORTANT CHANGE
            for (int j = i + 1; j < arr.length; j++) {

                swap(arr, i, j);

            }
        }

        return arr;
    }

    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);

        int n = scn.nextInt();

        int[][] arr = new int[n][n];

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                arr[i][j] = scn.nextInt();
            }
        }

        int[][] ans = Rotate90Degrees(arr);

        printRotatedArray(ans);
    }
}
