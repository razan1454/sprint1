public class SectionSeparator {
    public static void printSection(String title ) {
        System.out.println(title);
        System.out.println("-".repeat(title.length()));

    }
    public static void main(String[] args){
        String[] sections = {
                "Section 1: Introduction",
                "Section 2: Methods",
                "Section 3: conclusion"
        };
        for (String section : sections) {
            printSection(section);
        }
    }
}
