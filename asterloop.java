public class asterloop {
    public static void main(String [] args){
        int height = 7;
        int width = 5;

        for (int i = 0; i < height; i++)
        {

            for (int k = 0; k < width; k++)
            {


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
