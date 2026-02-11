public class treerevealloop {
    public static void main(String[] args ){
     String[][] directoryStructure = {
             {"Root", "0"},
             {"Documents", "1"},
             {"resume.pdf", "2"},
             {"letter.doc", "2"},
             {"photos", "1"},
             {"vacation.jpg", "2"},

     } ;
     for (String[] item : directoryStructure){
         int level = Integer.parseInt(item[1]);
         for (int i = 0; i < level; i++){
             System.out.print("\t");

         }

         System.out.println(item[0] + (level == 1 ? "\\ ": ""));
     }
    }
}
