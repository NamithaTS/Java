package io_concurrency;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class FileSearchMainApp {

    public static void main(String[] args) {

        String searchWord = "Java";

        String[] fileList = {
                "data1.txt",
                "data2.txt",
                "data3.txt"
        };

        ExecutorService pool = Executors.newFixedThreadPool(3);

        for (String file : fileList) {
            pool.execute(new SearchWorker(file, searchWord));
        }

        pool.shutdown();
    }
}