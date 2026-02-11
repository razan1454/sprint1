public class
asterisk2 {
    public static void main(String[] args){
        printFrame("keep learning ");
    }
    public static void printFrame(String message){
        int length = message.length() + 2;
        String border = "*". repeat(length);

        System.out.println(border);
        System.out.println("*" +  message + "*");
        System.out.println(border);

    }
}
