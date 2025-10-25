package app;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class WriteHardCodeApp {
    public static void main(String[] args) {
        try(FileWriter writer = new FileWriter("./src/app/text2.txt", true)) {
            Scanner sc = new Scanner(System.in);
            while(true) {
                String line = sc.nextLine();
                if(line.isEmpty()) break;
                writer.write(line + "\n");
            }

        } catch (IOException e){
            e.printStackTrace();
        }
    }
}
