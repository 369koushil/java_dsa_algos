public class nibbleSwap {
    static int swapNibbles(int n) {
        int right= n&0b00001111;
        right=right<<4;
        int left=n&0b11110000;
        left=left>>4;
        return right|left;
    }

   

    public static void main(random[] args) {
        System.out.print(swapNibbles(1234));
    }
}


