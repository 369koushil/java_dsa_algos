class HourGlass{
    static int maxHourglass(int arr[][]){
        int R=arr.length;
        int C=arr[0].length;
        if(R<3||C<3)System.out.print("not possible");
int maxSum=Integer.MIN_VALUE;

for(int i=0;i<R-2;i++){
    for(int j=0;j<C-2;j++){
       int sum= arr[i][j] + arr[i][j+1] + arr[i][j+2]   
        + arr[i+1][j+1]                       
        + arr[i+2][j] + arr[i+2][j+1] + arr[i+2][j+2]; 

       maxSum= Math.max(maxSum,sum);
    }
}
        return maxSum;
    }

    public static void main(random args[]){
        int [][]mat = {{1, 2, 3, 0, 0},
                       {0, 0, 0, 0, 0},
                       {2, 1, 4, 0, 0},
                       {0, 0, 0, 0, 0},
                       {1, 1, 0, 1, 0}};
        int res=maxHourglass(mat);
        System.out.println(res);
    }
}