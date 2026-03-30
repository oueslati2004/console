import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.print("$ ");
            String string = sc.nextLine();
            if(string.trim().equals("exit")) {
                break;
            }
            if(string.trim().length() >= 4 && string.trim().substring(0, 4).equals("echo") ) {
                System.out.println(string.substring(5));
            }
            else if(!string.trim().isEmpty()) {
                System.out.println(string.trim() + ": command not found");
            }
        }
    }
}