class Solution {
    public void rotate(int[][] matrix) {

        int row = matrix.length;
        int col = matrix[0].length;

        // Step 1: In-place transpose
        for(int i = 0; i < row; i++) {
            for(int j = i + 1; j < col; j++) {

                int temp = matrix[i][j];
                matrix[i][j] = matrix[j][i];
                matrix[j][i] = temp;
            }
        }

        // Step 2: Reverse each row
        for(int i = 0; i < row; i++) {

            int left = 0;
            int right = col - 1;

            while(left < right) {

                int temp = matrix[i][left];
                matrix[i][left] = matrix[i][right];
                matrix[i][right] = temp;

                left++;
                right--;
            }
        }
    }
}





class Solution {
    public int getSecondLargest(int[] arr) {
        int largest = Integer.MIN_VALUE;
        int secondLargest = Integer.MIN_VALUE;

        for(int i = 0; i < arr.length; i++){

            if(arr[i] > largest){
                secondLargest = largest;
                largest = arr[i];
            }
            else if(arr[i] > secondLargest
                    && arr[i] != largest){
                secondLargest = arr[i];
            }
        }

        if(secondLargest == Integer.MIN_VALUE){
            return -1;
        }
        else{
            return secondLargest;
        }
    }
