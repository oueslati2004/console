import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) throws Exception {
        String pathEnv = System.getenv("PATH");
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

                } else if (trimmed.isEmpty()) {
                    // do nothing

                } else {
                    // FIX 2: try to find and run the command as an external program
                    String[] parts = trimmed.split("\\s+");
                    String command = parts[0];
                    boolean found = false;

                    for (String dir : dirList) {
                        File f = new File(dir, command);
                        if (f.exists() && f.canExecute()) {
                            executecom(f.getAbsolutePath(), parts); // pass all parts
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
            // Execute through shell so argv[0] is program name, not full path
            // Build command like: /bin/sh -c "exec program_name arg1 arg2"
            StringBuilder cmdBuilder = new StringBuilder("exec ");
            for (int i = 0; i < inputParts.length; i++) {
                if (i > 0) {
                    cmdBuilder.append(" ");
                }
                // Quote arguments to handle spaces
                cmdBuilder.append("\"").append(inputParts[i]).append("\"");
            }

            String[] shellCmd = {"/bin/sh", "-c", cmdBuilder.toString()};
            ProcessBuilder pb = new ProcessBuilder(shellCmd);
            pb.inheritIO(); // pipes stdout/stderr to our shell's console
            Process process = pb.start();
            process.waitFor();

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}