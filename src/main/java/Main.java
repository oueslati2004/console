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
                else{System.out.println(string+": command not found");}
            }catch(StringIndexOutOfBoundsException e) {System.out.println(string+": command not found");}


        }
    }
}
