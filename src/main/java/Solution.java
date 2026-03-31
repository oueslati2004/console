import java.io.File;

public class Solution {
    public static Boolean search(File file, String command){
        File[]  files=file.listFiles();
        if(files!=null ) {
            for (File f : files) {
                if (f.getName().equals(command + ".exe") && f.canExecute()) {
                    return true;

                }
            }
        }
        return false;

    }
}
