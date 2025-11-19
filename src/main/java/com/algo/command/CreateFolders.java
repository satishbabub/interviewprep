package main.java.com.algo.command;

public class CreateFolders {


    public static void main(String[] args) {

        try {
            int i = 10;
            String outputDir = "row";
            while (i <= 48) {
                outputDir = outputDir + "" + i;
                ProcessBuilder processBuilder1 = new ProcessBuilder("cmd.exe", "/c", "mkdir " + String.format("C:\\Projects\\results\\%s", outputDir));
                processBuilder1.start();
                Process process1 = processBuilder1.start();
                process1.waitFor();
                i++;
                outputDir = "row";
            }
        } catch (Exception e) {
            System.out.println(String.format("Exception in running package command %s", e));
        }
    }
}
