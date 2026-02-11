public class starmountainloop {
    public static void main (String[] args){
     int row = 5;

     for (int i = 1; i<= row; i++){
         for (int j = i; j < row; j++){
             System.out.print(" ");

         }
         for (int t = 1; t <= (2 * i - 1); t++){
             System.out.print("*");

         }
         System.out.println();

     }
    }




}
