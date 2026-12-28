class Solution {
    public int[][] transpose(int[][] matrix) {
        int b = matrix.length; int a = matrix[0].length;
        int[][] result =new int [a][b];
        for(int i=0;i<b;i++){
            for(int j=0;j<a;j++){
                result[j][i]=matrix[i][j];
            }
        }
        return result;
    }
}