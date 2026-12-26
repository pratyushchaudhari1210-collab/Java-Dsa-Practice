public class getith{
    public static void getithbit(int n,int i){
        int bitmask=1<<i;
        if((n & bitmask)==0){
        System.out.println("The "+i+"th bit is 0");
        }
        else{
        System.out.println("The "+i+"th bit is 1");
        }
    }
    public static void main(String[] args) {
        int n=15;
        int i=2;
        getithbit(n,i);
    }
}