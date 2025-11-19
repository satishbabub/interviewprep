package main.java.com.algo.general;

import com.google.common.base.Stopwatch;

import java.util.concurrent.TimeUnit;

public class StopWatchTest {
    //private static final SecureLogger LOGGER = SecureLogger.getLogger(StopWatchTest.class);
    public static void main(String[] args) throws Exception{

        Stopwatch stopWatch = Stopwatch.createStarted();
        Thread.sleep(1289);

        /*System.out.println("completed in {}.{}s" +
                stopWatch.elapsed(TimeUnit.SECONDS) +
                stopWatch.elapsed(TimeUnit.MILLISECONDS) / 100 % 10);*/

        System.out.println(String.format("completed in %s  %s" ,
                stopWatch.elapsed(TimeUnit.SECONDS),
                stopWatch.elapsed(TimeUnit.MILLISECONDS) / 100 % 10));

        System.out.println(String.format("completed in %s  %s" ,
                stopWatch.elapsed(TimeUnit.SECONDS),
                TimeUnit.MILLISECONDS.toSeconds(stopWatch.elapsed(TimeUnit.MILLISECONDS))));

    }
}
