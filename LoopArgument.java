public class LoopArgument {
    public static void main(String[] args) {

        int count = 0;
        int sum = 0;
        for (String arg : args) {
            count = Integer.parseInt(arg);
            if (count % 2 == 0)
            sum = sum + count;
        }
        IO.println("Sum : " + sum);
    }
}
