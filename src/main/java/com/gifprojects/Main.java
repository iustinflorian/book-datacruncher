package com.gifprojects;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        BookDownloader downloader = new BookDownloader();

        System.out.print("Please provide book's url: ");
        String text = downloader.downloadBook(sc.nextLine());
        System.out.print("Number of threads to be used: ");
        Integer threadNumber  = sc.nextInt();
        System.out.print("Text multiplier for precise time analysis: ");
        Integer multiplier  = sc.nextInt();

        TextProcessing processor = new TextProcessing();
        String[] array = processor.multiplyText(text, multiplier);

        BookAnalyzer analyzer = new BookAnalyzer();
        analyzer.runSingleThreadAnalysis(array);

        System.out.println("\n---------------------------");

        analyzer.runMultiThreadAnalysis(array, threadNumber);
    }
}