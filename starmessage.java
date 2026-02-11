public class starmessage {
    public static void main(String[] args){
        String message = "keep learning";
        int messageLength = message.length();


        System.out.println("*".repeat(messageLength + 4));

        System.out.println("*" + " ".repeat(messageLength + 2) + "*");

        System.out.println("*  " + message + "*");
        System.out.println("*" + " ".repeat(messageLength + 2) + "*");
        System.out.println("*".repeat(messageLength + 4));


    }
}
