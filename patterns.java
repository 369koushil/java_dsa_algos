import java.util.Scanner;
class patterns{
    static void pattern1(int n){
        int rows=2*n-1;
        int stars;
        
        for(int i=1;i<=rows;i++){
            if(i>n){ stars=2*n-i;}
            else{
                stars=i;
            }
            for(int j=1;j<=stars;j++){
                System.out.print("* ");
            }
            System.out.println();
        }
        }
static void pattern2(int n){
    int numb;
    for (int i=1;i<=n;i++){
        if(i%2==0){numb=1;}
        else{ numb=0;}
        for(int j=1;j<=i;j++){
            System.out.print(numb+" 5");
            numb=1-numb;
        }System.out.println();
    }
}
static void pattern3(int n){
   for(int i=1;i<=n;i++){
    for(int j=1;j<=i;j++){
        System.out.print(j);
    }
    for(int j=1;j<=n-i;j++){
        System.out.print("  ");
    }
    for(int k=i;k>=1;k--){
        System.out.print(k);
    }
    System.out.println();
   }
}
static void pattern4(int n){
  int numb=1;
for(int i=1;i<=n;i++){
    for(int j=1;j<=i;j++){
        System.out.print(numb);
        numb=numb+1;
    }System.out.println();
}
}
static void pattern5(int n){
    char a='A';
    for(int i=n;i>=1;i--){
        for(char j=1;j<=i;j++){
       System.out.print(a);
        }System.out.println();a++;
    }
}

static void pattern6(int n){
    
    
    for(int i=1;i<=n;i++){
        char a='A';
        int breakpoint=(2*i-1)/2;
        for(int j=1;j<=n-i;j++){
            System.out.print(" ");
        }
        for(int  j=1;j<=2*i-1;j++){
            System.out.print(a);
            if(j<=breakpoint){a++;}
            else{a--;}
        }System.out.println();
    }
}
static void pattern7(int n){
    for(int i=0;i<n;i++){
        for(char c=(char)('e' - i);c<='e';c++){
 System.out.print(c);
        }System.out.println();
    }
}

public static void pattern9(int n){
    for(int i =0;i<2*n;i++){
        for(int j=1;j<=2*n-2*i;j++){
            
        }
    }
}

public static void pattern10(int n){

int stars,spaces;
    for( int i=0;i<=2*n;i++){
        if(i<=3){
            stars=n-i;
             spaces=i;
        }else{
             stars=i-n;
             spaces=2*n-i;
        }
for( int j=1;j<=stars;j++){
System.out.print("*");
}

for(int j=1;j<=spaces;j++){
    System.out.print("  ");
    }

for(int j=1;j<=stars;j++){
    System.out.print("*");
    }
    System.out.println();

    }
}
public static void main(random[] args) {
        Scanner s=new Scanner(System.in);
        int n=s.nextInt();
        pattern6(n);
        s.close();
    }
}