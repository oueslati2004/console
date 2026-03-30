import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // TODO: Uncomment the code below to pass the first stage
        Scanner sc = new Scanner(System.in);
        while(true) {
            System.out.print("$ ");
            String string = sc.nextLine();
            if(string.equals("exit")) {break;}
            try {
                if (string.trim().substring(0, 4).equals("echo")) {
                    System.out.println(string.substring(5));
                }
                else if (string.trim().substring(0, 4).equals("type")) {
                        String command = string.substring(5);
                        switch (command) {
                            case "echo":
                                System.out.println("echo is a shell builtin" );
                                break;
                            case "exit":
                                System.out.println("exit is a shell builtin");
                                break;
                            case "type":
                                System.out.println("type is a shell builtin");
                                break;
                            default:
                                System.out.println(command+": command not found");
                        }
                    }

                else{System.out.println(string+": command not found");}
            }catch(StringIndexOutOfBoundsException e) {System.out.println(string+": command not found");}


        }
    }
}
