public class MultiArray {

    public static void main(String[] args) {

        int[][] matrix = {
            {1, 2, 3},
            {4, 5, 6},
            {7, 8, 9}
        };

        System.out.println("Original Matrix:");
        printMatrix(matrix);

        System.out.println("\nSum of all elements: " + getSum(matrix));

        System.out.println("\nTranspose Matrix:");
        printMatrix(getTranspose(matrix));

        System.out.println("\nRow-wise Sum:");
        rowSum(matrix);

        System.out.println("\nColumn-wise Sum:");
        columnSum(matrix);

        System.out.println("\nDiagonal Sum: " + diagonalSum(matrix));

        System.out.println("\nMaximum Element: " + findMax(matrix));

        System.out.println("Minimum Element: " + findMin(matrix));
    }

    // Print matrix
    public static void printMatrix(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }
    }

    // Sum of all elements
    public static int getSum(int[][] arr) {
        int sum = 0;
        for (int[] row : arr) {
            for (int val : row) {
                sum += val;
            }
        }
        return sum;
    }

    // Transpose of matrix
    public static int[][] getTranspose(int[][] arr) {
        int[][] result = new int[arr[0].length][arr.length];

        for (int i = 0; i < arr.length; i++) {
            for (int j = 0; j < arr[i].length; j++) {
                result[j][i] = arr[i][j];
            }
        }
        return result;
    }

    // Row-wise sum
    public static void rowSum(int[][] arr) {
        for (int i = 0; i < arr.length; i++) {
            int sum = 0;
            for (int j = 0; j < arr[i].length; j++) {
                sum += arr[i][j];
            }
            System.out.println("Row " + i + ": " + sum);
        }
    }

    // Column-wise sum
    public static void columnSum(int[][] arr) {
        for (int j = 0; j < arr[0].length; j++) {
            int sum = 0;
            for (int i = 0; i < arr.length; i++) {
                sum += arr[i][j];
            }
            System.out.println("Column " + j + ": " + sum);
        }
    }

    // Diagonal sum
    public static int diagonalSum(int[][] arr) {
        int sum = 0;
        for (int i = 0; i < arr.length; i++) {
            sum += arr[i][i];
        }
        return sum;
    }

    // Find maximum element
    public static int findMax(int[][] arr) {
        int max = arr[0][0];
        for (int[] row : arr) {
            for (int val : row) {
                if (val > max) {
                    max = val;
                }
            }
        }
        return max;
    }

    // Find minimum element
    public static int findMin(int[][] arr) {
        int min = arr[0][0];
        for (int[] row : arr) {
            for (int val : row) {
                if (val < min) {
                    min = val;
                }
            }
        }
        return min;
    }
}