 class Main
{
	public static void main(String[] args) {
	   String a="aaaaaababa";
	   String b="abab";
	   int t=0;
	   int p=0;
	   int h=1;
	   
	   int n=a.length();
	   int m=b.length();
	   for(int i=0;i<m;i++){
	       t=(t*256+a.charAt(i))%101;
	       p=(p*256+b.charAt(i))%101;
	   }
	   
	   for(int i=0;i<m-1;i++){
	       h=(h*256)%101;
	   }
	   
	   for(int i=0;i<=n-m;i++){
	       int j;
	       if(t==p){
	           for(j=0;j<m;j++){
	               if(a.charAt(j+i)!=b.charAt(j))break;
	           }
	           if(j==m){
	           System.out.print("index at "+i);
	           return;
	       }
	       }
	       
	       if(i<n-m){
	           t=((256*(t-h*a.charAt(i)))+(a.charAt(i+m)))%101;
	       }
	       if(t<0){
	           t=t+101;
	       }
	   }
	   
	   
	}
}

