import java.io.File;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        String pathEnv = System.getenv("PATH");
        String pwdEnv = Paths.get("").toAbsolutePath().toString();
        ArrayList<String> dirList = new ArrayList<>();

        if (pathEnv != null && !pathEnv.isEmpty()) {
            for (String dir : pathEnv.split(File.pathSeparator)) {
                dirList.add(dir);
            }
        }

        Scanner sc = new Scanner(System.in);
        while (true) {
            System.out.print("$ ");
            String input = sc.nextLine();

            if (input.equals("exit 0") || input.equals("exit")) {
                break;
            }

            try {
                String trimmed = input.trim();
                if (trimmed.startsWith("cd ")) {
                    String path = trimmed.substring(3);
                    File f = new File(path);
                    if (f.exists()) {
                        pwdEnv = path;
                    }
                    else{
                        System.out.println("cd: "+path+": No such file or directory");
                    }

                }

                else if (trimmed.startsWith("echo ")) {
                    System.out.println(trimmed.substring(5));


                }
                else if (trimmed.startsWith("pwd")) {
                    System.out.println(pwdEnv);
                }
                else if (trimmed.startsWith("type ")) {
                    String command = trimmed.substring(5).trim();

                    switch (command) {
                        case "pwd":
                        case "echo":
                        case "exit":
                        case "type":
                            System.out.println(command + " is a shell builtin");
                            break;
                        default:
                            boolean found = false;
                            for (String dir : dirList) {
                                File f = new File(dir, command);
                                if (f.exists() && f.canExecute()) {
                                    // FIX 1: print the path, don't execute it
                                    System.out.println(command + " is " + dir + File.separator + command);
                                    found = true;
                                    break;
                                }
                            }
                            if (!found) {
                                System.out.println(command + ": not found");
                            }
                    }

                }
                else if (trimmed.isEmpty()) {
                    // do nothing

                }
                else {
                    // FIX 2: try to find and run the command as an external program
                    String[] parts = trimmed.split("\\s+");
                    String command = parts[0];
                    boolean found = false;

                    for (String dir : dirList) {
                        File f = new File(dir, command);
                        if (f.exists() && f.canExecute()) {
                            executecom(f.getName(), parts); // pass all parts
                            found = true;
                            break;
                        }
                    }
                    if (!found) {
                        System.out.println(command + ": command not found");
                    }
                }

            } catch (StringIndexOutOfBoundsException e) {
                System.out.println(input + ": command not found");
            }
        }
    }

    // FIX 3: accept the full args array from user input
    public static void executecom(String fpath, String[] inputParts) {
        try {



            ProcessBuilder pb = new ProcessBuilder(inputParts);
            pb.inheritIO(); // pipes stdout/stderr to our shell's console
            Process process = pb.start();
            process.waitFor();

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}