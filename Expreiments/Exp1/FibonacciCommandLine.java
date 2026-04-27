public class FibonacciCommandLine {
    public static void main(String[] args) {
        int n = Integer.parseInt(args[0]); // This line simply converts like we give strings during command arguments this basically lets cmd knows it is a int
        int a = 0, b =1;
        long sum =0;
        for(int i = 0; i <n;i++){
            System.out.println(a+" ");
            sum +=a;
            int c = a + b; a = b; b = c;  // shift: next = prev + curr
        }
        System.out.println("Sum of the fibonachi" +sum);
    }
}
