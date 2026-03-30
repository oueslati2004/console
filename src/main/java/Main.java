import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.print("$ ");
            String string = sc.nextLine();
            String[] parts = string.trim().split(" ", 2);
            String command = parts[0];
            
            if (command.equals("exit")) {
                break;
            } else if (command.equals("echo")) {
                if (parts.length > 1) {
                    System.out.println(parts[1]);
                } else {
                    System.out.println();
                }
            } else {
                System.err.println(string.trim() + ": command not found");
            }
        }
    }
}