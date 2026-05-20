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

    public static void executecom(String fpath, String[] inputParts) {
        try {
            StringBuilder cmdBuilder = new StringBuilder("exec ");
            for (int i = 0; i < inputParts.length; i++) {
                if (i > 0) {
                    cmdBuilder.append(" ");
                }
                cmdBuilder.append("\"").append(inputParts[i]).append("\"");
            }

            String[] shellCmd = {"/bin/sh", "-c", cmdBuilder.toString()};
            ProcessBuilder pb = new ProcessBuilder(shellCmd);
            pb.inheritIO();
            Process process = pb.start();
            process.waitFor();

        } catch (IOException | InterruptedException e) {
            e.printStackTrace();
        }
    }
}