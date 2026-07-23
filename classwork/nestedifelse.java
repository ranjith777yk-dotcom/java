public class nestedifelse {
    public static void main(String[] args) {
        int marks = 50;

        if (marks >= 50) {
            if (marks >= 40) {
                System.out.println("a");
            } else {
                System.out.println("b");
            }
        } else {
            if (marks >= 40) {
                System.out.println("c");
            } else {
                System.out.println("fail");
            }
        }
    }
}