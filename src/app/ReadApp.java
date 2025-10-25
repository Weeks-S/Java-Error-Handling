package app;

import java.io.*;

public class ReadApp {
    public static void main(String[] args) {
//        Scanner and BufferedReader can be used to read file
//        BufferedReader has higher performance for reading a big scaled file than Scanner
//        For a smaller scale it's better to use Scanner
        /*  new Scanner(new File("input.txt"));
        *   new BufferedReader(new FileReader("input.txt")) */

        BufferedReader br = null;
        Reader fr = null;

//        try {
//            fr = new FileReader("./src/app/Putri-iklan-lirik.txt");
//            br = new BufferedReader(fr);
//
//            while(true){
//                String line = br.readLine();
//                if(line == null){
//                    break;
//                }
//                System.out.println(line);
//            }
//        } catch (IOException e) {
//            System.err.println("Error reading file." + e.getMessage());
//        } finally {
//            try {
//                if (fr != null) fr.close();
//                if (br != null) br.close();
//            } catch (IOException e){
//                System.err.println("Error closing file." + e.getMessage());
//            }
//        }
        try(BufferedReader io = new BufferedReader(new FileReader("./src/app/Putri-iklan-lirik.txt"))) {
            while (true) {
                String line = io.readLine();
                if (line == null) {
                    break;
                }
                System.out.println(line);
            }

        } catch (IOException e){
            System.err.println("Error reading file" + e.getMessage());
        }

    }
}
