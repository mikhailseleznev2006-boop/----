import java.io.File;
import java.util.Arrays;
import java.util.List;

public class Four {
    public static void listFirstFive(String directoryPath) {
        File dir = new File(directoryPath);

        if (!dir.exists() || !dir.isDirectory()) {
            System.out.println("Invalid directory: " + directoryPath);
            return;
        }

        File[] files = dir.listFiles();
        if (files == null) {
            System.out.println("Cannot read directory contents.");
            return;
        }

        List<File> fileList = Arrays.asList(files);
        System.out.println("First 5 items in \"" + directoryPath + "\":");
        
        int count = Math.min(5, fileList.size());
        for (int i = 0; i < count; i++) {
            System.out.println((i + 1) + ". " + fileList.get(i).getName());
        }
    }

    public static void main(String[] args) {
        listFirstFive("."); 
    }
}