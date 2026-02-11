public class loop2 {
    public static void main(String[] args) {
        String message = "Keep Learning";
        int messageLength = message.length();
        int totalLength = messageLength + 4;
        for (int i = 0; i < totalLength; i++) {
            System.out.print("*");
        }
        System.out.println();


        System.out.println("*" + " ".repeat(totalLength - 2) + "*");


        System.out.println("*  " + message + "  *");


        System.out.println("*" + " ".repeat(totalLength - 2) + "*");


        for (int i = 0; i < totalLength; i++) {
            System.out.print("*");
        }
        System.out.println();
    }
}


