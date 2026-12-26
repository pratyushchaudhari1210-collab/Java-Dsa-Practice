public class updateith{
    public static int updateIthbit(int n, int i, int newBit){
        // Clear the ith bit
        n = n & (~(1<<i));
        // Set the ith bit to newBit
        int bitMask = (newBit<<i);
        return n|bitMask;
    }
    public static void main(String args[]){
        IO.print(updateIthbit(10, 2, 1));
    }
}
