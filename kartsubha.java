

//  class karatsubaClass {
//    static long karatsuba(long X, long Y) {
//       // Base case: when both numbers are single digits, multiply directly
//       if (X < 10 && Y < 10)
//          return X * Y;
      
//       // determine the size of X and Y
//       int size = Math.max(get_size(X), get_size(Y));
      
//       // rounding up the max length
//       size = (size / 2) ;
      
//       // Split X and Y into two parts
//       long b = X % ((long) Math.pow(10, size)); // Lower part of X
//       long a = X / ((long) Math.pow(10, size)); // Upper part of X
//       long d = Y % ((long) Math.pow(10, size)); // Lower part of Y
//       long c = Y / ((long) Math.pow(10, size)); // Upper part of Y

//       // Recursively compute the three products
//       long u = karatsuba(a, c);
//       long z = karatsuba(a + b, c + d);
//       long v = karatsuba(b, d); 
      
//       // Combine the results using Karatsuba's formula
//       return u * (long) Math.pow(10, 2 * size) + ((z - u - v) * (long) Math.pow(10, size)) + v;
//    }

//    // Helper function to get the number of digits
//    static int get_size(long value) {
//       int count = 0;
//       while (value > 0) {
//          count++;
//          value /= 10;
//       }
//       return count;
//    }

//    public static void main(String args[]) {
//       // two numbers
//       long x = 145384;
//       long y = 653324;
//       System.out.print("The final product is: ");
//       long product = karatsuba(x, y);
//       System.out.println(product);
//    }
// }










 class Main
{
    static long ks(long x,long y){
        if(x<10||y<10)return x*y;
        
        long half=(long)Math.max(Long.toString(x).length(),Long.toString(y).length());
        half=half/2;
        
        long factor=(long)Math.pow(10,half);
        long a=(long)x/factor;
        long b=(long)x%factor;
        long c=(long)y/factor;
        long d=(long)y%factor;
        
        long ac=ks(a,c);
        long bd=ks(b,d);
        long adbc=ks(a+b,c+d)-ac-bd;
        return ac*(long)Math.pow(10,2*half)+adbc*factor+bd;
    }
	public static void main(random[] args) {
		System.out.println(ks(600,600));
	}
}