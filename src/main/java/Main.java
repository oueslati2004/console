import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        // PATH is passed as a single env string like "/usr/bin:/usr/local/bin"
        // Get it from the environment instead of args
        String pathEnv = System.getenv("PATH");
        ArrayList<String> dirList = new ArrayList<>();

        if (pathEnv != null && !pathEnv.isEmpty()) {
            String[] dirs = pathEnv.split(File.pathSeparator); // ":" on Linux, ";" on Windows
            for (String dir : dirs) {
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

                if (trimmed.startsWith("echo ")) {
                    System.out.println(trimmed.substring(5));

                } else if (trimmed.startsWith("type ")) {
                    String command = trimmed.substring(5).trim();

                    switch (command) {
                        case "echo":
                        case "exit":
                        case "type":
                            System.out.println(command + " is a shell builtin");
                            break;
                        default:
                            boolean found = false;
                            for (String dir : dirList) {
                                File f = new File(dir, command); // proper path joining
                                if (f.exists() && f.canExecute()) {
                                    System.out.println(command + " is " + f.getAbsolutePath());
                                    found = true;
                                    break;
                                }
                            }
                            if (!found) {
                                System.out.println(command + ": not found");
                            }
                    }

                } else if (trimmed.isEmpty()) {
                    // do nothing

                } else {
                    String[] parts = trimmed.split("\\s+");
                    String command = parts[0];
                    boolean found = false;
                    
                    for (String dir : dirList) {
                        File f = new File(dir, command);
                        if (f.exists() && f.canExecute()) {
                            executecom(f.getAbsolutePath(), parts);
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
    public static void executecom(String fpath, String[] parts){
        try {
            ArrayList<String> cmdList = new ArrayList<>();
            cmdList.add(fpath);
            cmdList.add(parts[0]);
            for (int i = 1; i < parts.length; i++) {
                cmdList.add(parts[i]);
            }

            ProcessBuilder pb = new ProcessBuilder(cmdList);

            pb.inheritIO();

            Process process = pb.start();

            int exitCode = process.waitFor();

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}