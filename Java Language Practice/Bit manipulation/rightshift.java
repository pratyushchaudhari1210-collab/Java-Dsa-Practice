public class rightshift {
    public static void main(String[] args) {
        int num = 16; // Example number
        int shiftBy = 2; // Number of positions to shift

        int result = num >> shiftBy; // Right shift operation

        System.out.println("Original number: " + num);
        System.out.println("After right shifting by " + shiftBy + " positions: " + result);
    }
}