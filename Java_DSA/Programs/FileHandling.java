package Programs;

import java.io.File;
import java.io.IOException;
import java.io.FileWriter;

public class FileHandling {
    public static void main(String[] arges){
        File file = new File("Programs.Robot.txt");
        try {
            if(file.createNewFile()){
                System.out.println("File Created");
            }else{
                System.out.println("File already exist");
            }
            FileWriter writer = new FileWriter("Programs.Robot.txt");
            writer.write("File Exists: " + file.exists());
            writer.write("\nFile name: " + file.getName());
            writer.write("\nFile path: " + file.getAbsolutePath());

            writer.close();
            System.out.println("Data saved");
        }catch (IOException e){
            System.out.println("File already exist");
        }
    }
}

