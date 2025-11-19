package main.java.com.algo.general;

import java.nio.file.Files;

public class TempDirectory {
    public static void main(String[] args) throws Exception{
        String tmpdir = Files.createTempDirectory("tmpDirPrefix").toFile().getAbsolutePath();
        String tmpDirsLocation = System.getProperty("java.io.tmpdir");
        String justtmpdir = Files.createTempDirectory(null).toFile().getAbsolutePath();
        System.out.println("tmpDir location " +tmpdir);
        System.out.println("tmpDir location " +tmpDirsLocation);
        System.out.println("tmpDir location " +justtmpdir);
    }
}
