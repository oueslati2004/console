import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        System.out.print("$ ");
        Scanner sc = new Scanner(System.in);
        String string = sc.nextLine();
        System.out.println(string+": command not found");
    }
}