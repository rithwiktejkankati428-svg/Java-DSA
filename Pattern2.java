public class Pattern2 {
    public static void main(String[] args) {

        for (int i = 0; i <= 5 * i * 2; i++) {

            // Spaces
            for (int j = 0; j <= 5 - i ; j++) {
                System.out.print(" ");
            }

            // Stars
            for (int j = 0; j <= 5 * i * 2; j++) {
                System.out.print(" * ");
            }

            System.out.println();
        }
    }
}