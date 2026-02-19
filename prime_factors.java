




class bb{
    public static void main(String args[]){
        int n=5;
        // for(int i=1;i<=n;i++){
        //     for(int j=1;j<=i;j++)System.out.print(j+" ");
        //     System.out.println();
        // }

        // for(int i=n;i>=1;i--){
        //     for(int j=1;j<=i;j++)System.out.print(j+" ");
        //     System.out.println();
        // }

        // for(int i=1;i<=n;i++){
        //     for(int j=i;j<=n-1;j++)System.out.print(" ");
        //     for(int j=1;j<=2*i-1;j++)System.out.print(j);
        //     System.out.println();
            
        // }

        // for(int i=n-1;i>=1;i--){
        //     for(int j=i;j<=n-1;j++)System.out.print(" ");
        //     for(int j=1;j<=2*i-1;j++)System.out.print(j);
        //     System.out.println();
        // }
      int size=2*n-1;
        for(int i=0;i<=size;i++){
            for(int j=0;j<=size;j++){
                int t=i;
                int l=j;
                int r=size-j-1;
                int b=size-i-1;
                int min=Math.min(Math.min(t,l),Math.min(r,b));
                System.out.print(n-min+" ");
            }System.out.println();
        }
    }
}