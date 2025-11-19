package main.java.com.algo.command;

import java.io.FileInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import java.util.Scanner;

public class CommandRunnerDir {

    public static void main(String[] args) {

        String command = "veracode package --type dir --source %s --trust --output %s --debug > %s";
        try {
            String path = "C:\\Projects\\results\\repos.txt";
            InputStream inputStream = new FileInputStream(path);
            Scanner scanner = new Scanner(inputStream, StandardCharsets.UTF_8.name());

            String repo;
            String outputDir;
            while (scanner.hasNextLine()) {
                repo = scanner.nextLine();
                outputDir = String.format("C:\\Projects\\results\\%s", repo.substring(repo.lastIndexOf("/") + 1).trim());
                String commandToRun = String.format(command, repo, outputDir, outputDir + "\\debug_output.txt");
                System.out.println("Running package command for "+ commandToRun);

                ProcessBuilder processBuilder1 = new ProcessBuilder("cmd.exe", "/c", "mkdir "+outputDir);
                processBuilder1.start();
                Process process1 = processBuilder1.start();
                process1.waitFor();


                ProcessBuilder processBuilder = new ProcessBuilder("cmd.exe", "/c", commandToRun);
                processBuilder.redirectErrorStream(true);
                processBuilder.redirectOutput(ProcessBuilder.Redirect.INHERIT);
                //Process process = Runtime.getRuntime().exec(commandToRun);
                Process process = processBuilder.start();

                int exitCode = process.waitFor();
                if (exitCode != 0) {
                    System.out.println("Package command failed for repo: " + repo);
                } else {
                    System.out.println("Successfully completed running package command for repo: " + repo);
                }
            }
        } catch (Exception e) {
            System.out.println(String.format("Exception in running package command %s", e));
        }
    }
}
