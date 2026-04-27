public class CommandLineArgs {
    public static void main(String[] args) {
        if (args.length > 0) {
            System.out.println("Hello, " + args[0] + "!"); // During the time of running you have to place the input
        } else {
            System.out.println("Please provide a name next time."); // IF no arguments were passed then this would have print
        }
    }
}
