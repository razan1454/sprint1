public class alignedtraingleloop {
    public static void main (String[] args){
        int row = 6;


        for (int i = 1; i <= row; i++){
            for(int j = 1; j <= row; j++){
                System.out.print(" ");
            }

         for (int l = 1; l <= (1 * i - 1); l++){
             System.out.print("*");

         }
            System.out.println();

        }
    }
}
