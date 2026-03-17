public class ForEach {
    public static void main(String[] args) {

        double[] numbers = {85.5, 90.0, 78.5};
        for (int i = 0; i < numbers.length; i++) {
            System.out.println(numbers[i]);
        }

        System.out.println("--------");

        double[] scores = {85.5, 90.0, 78.5};
        for (double score : scores) {
            System.out.println(score);
        }
    }
}