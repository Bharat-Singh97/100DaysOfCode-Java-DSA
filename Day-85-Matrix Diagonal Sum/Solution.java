class Solution {
    public int diagonalSum(int[][] mat) {

        int sum = 0;
        for(int i = 0; i < mat.length; i++){
            //Primary Diagonal sum
            sum +=mat[i][i];  //i==j

            //Secondaory Diagonal sum 
            if(i != mat.length-1-i) {
                sum += mat[i][mat.length-1-i]; // i+j =  n-1 --> j = n-1-i  3(0,2) number of rows 3-1 = 2
            }
        }
                    return sum;

    }
}
