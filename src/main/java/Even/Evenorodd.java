package Even;

public class Evenorodd {

    public static String Even(int num) {
        if (num % 2 == 0) {
            return "even";
        } else {
            return "odd";
        }
    }

    public static void main(String[] args) {
        System.out.println(Even(51));
    }
}
