import java.util.*;

public class FileSystemSim {

    List<String> files = new ArrayList<>();

    public void createFile(String name) {

        files.add(name);

        System.out.println(name + " created");
    }

    public void deleteFile(String name) {

        if (files.remove(name)) {
            System.out.println(name + " deleted");
        } else {
            System.out.println("File not found");
        }
    }

    public void showFiles() {

        System.out.println("Files:");

        for (String f : files) {
            System.out.println(f);
        }
    }
}