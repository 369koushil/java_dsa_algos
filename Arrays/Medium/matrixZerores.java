class Solution1 {
    public static void row(int [][]matrix,int i,int m,int n){
       for(int k=0;k<n;k++){
        if(matrix[i][k]!=0){
            matrix[i][k]=-1;
        }
       }
    }
    public static void col(int [][]matrix,int i,int m,int n){
       for(int k=0;k<m;k++){
        if(matrix[k][i]!=0){
            matrix[k][i]=-1;
        }
       }
    }
    public void setZeroes(int[][] matrix) {
        int m=matrix.length;
        int n=matrix[0].length;
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]==0){
                    row(matrix,i,m,n);
                    col(matrix,j,m,n);
                }
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]==-1)matrix[i][j]=0;
            }
        }
    }
}


class Solution {
    public void setZeroes(int[][] matrix) {
         int m=matrix.length;
        int n=matrix[0].length;
        int row[]=new int[m];
        int col[]=new int[n];
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
                if(matrix[i][j]==0){
                    row[i]=1;
                    col[j]=1;
                }
            }
        }
        for(int i=0;i<m;i++){
            for(int j=0;j<n;j++){
               if(col[j]==1||row[i]==1){
                matrix[i][j]=0;
               }
            }
        }
    }
}