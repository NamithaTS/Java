package io_concurrency;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class SearchWorker implements Runnable {

    private String filePath;
    private String searchKey;

    public SearchWorker(String filePath, String searchKey) {
        this.filePath = filePath;
        this.searchKey = searchKey;
    }

    @Override
    public void run() {

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {

            String content;

            while ((content = br.readLine()) != null) {
                if (content.toLowerCase().contains(searchKey.toLowerCase())) {
                    System.out.println(Thread.currentThread().getName() +
                            " → Match found in: " + filePath);
                }
            }

        } catch (IOException ex) {
            System.out.println("Unable to process file: " + filePath);
        }
    }
}