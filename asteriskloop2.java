public class asteriskloop2 {
    public static void main(String[] args) {
        int height = 5;
        int width = 7;

        for (int i = 0; i < height; i++) {
            for (int k = 0; k < width; k++) {

                if (i == 0 || i == height - 1 || k == 0 || k == width - 1) {
                    System.out.print("*");
                } else {
                    System.out.print(" ");
                }
            }
            System.out.println();
        }
    }
}
