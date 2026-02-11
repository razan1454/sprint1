public class studentinfo {
    public static void main(String[] args){
        printStu("John", 20);
        printStu("Sarah", 22);

    }
    public static void printStu(String name, int age){
        System.out.print(name + "\t"+ age);
        System.out.println();
    }
}
