public class exception1 {
    public static void main(String[] args) {
        int[] scores = {80, 90, 85};

        try {
            System.out.println(scores[3]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("index out of range");
        }
    }
}
