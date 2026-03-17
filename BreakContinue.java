public class BreakContinue {
    public static void main(String[] args) {

        for (int i = 0; i < 10; i++) {
            if (i == 5) {
                System.out.println("พบเลข 5!");
                break;
            }
            System.out.println("i = " + i);
        }

        System.out.println("------");

        for (int i = 0; i < 10; i++) {
            if (i % 2 == 0) {
                continue;
            }
            System.out.println("เลขคี่: " + i);
        }
    }
}


