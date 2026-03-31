import java.io.File;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        String pathEnv = System.getenv("PATH");
        String[] dirList = pathEnv.split(File.pathSeparator);

        //DirList.forEach(s->System.out.println(s));
        File file;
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
                                Boolean find = false;
                                for(String dir:dirList){
                                    if(Solution.search(dir, command)){
                                        System.out.println(command+" is "+new File(dir, command).getAbsolutePath());
                                        find=true;
                                        break;

                                    }
                                }

                                if(!find){
                                    System.out.println(command+": not found");
                                }

                        }
                    }

                else{System.out.println(string+": command not found");}
            }catch(StringIndexOutOfBoundsException e) {System.out.println(string+": command not found");}


        }
    }

}