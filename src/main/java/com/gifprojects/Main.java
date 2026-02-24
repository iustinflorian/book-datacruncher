package com.gifprojects;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Please provide book's url: ");

        String text = downloadBook(sc.nextLine());
        String[] words = text.split("[^a-zA-Z]+");

        runSingleThreadAnalysis(words);
    }

    private static String downloadBook(String url){
        try {
            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();
            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
            System.out.println("Downloading book...");
            return response.body();
        } catch (Exception e) {
            throw new RuntimeException("Error: " + e.getMessage());
        }
    }

    private static void runSingleThreadAnalysis(String[] words){
        System.out.println("\n---- Starting single thread analysis ----");

        long startTime = System.currentTimeMillis();

        int wordCount = 0;
        long totalChar = 0;
        String longestWord = "";
        int longestWordLength = Integer.MIN_VALUE;

        for (String word : words){
            wordCount++;
            totalChar+=word.length();
            if (word.length() > longestWordLength){
                longestWord = word;
                longestWordLength = word.length();
            }
        }

        System.out.println("Stats:" + "\nWord count: " + wordCount + "\nTotal characters: " + totalChar);
        System.out.println("Longest word is " + longestWord + " with length " + longestWordLength +"\n");

        long stopTime = System.currentTimeMillis();

        System.out.println("Time analysis (single-thread): " + (stopTime-startTime) + " milliseconds.");
    }
}


