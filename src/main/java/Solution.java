import java.io.File;

public class Solution {
    public static Boolean search(String directory, String command){
        File f = new File(directory, command);
        return f.exists() && f.canExecute();
    }
}