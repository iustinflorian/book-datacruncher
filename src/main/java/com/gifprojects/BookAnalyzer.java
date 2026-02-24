package com.gifprojects;

public class BookAnalyzer {
    public void runSingleThreadAnalysis(String[] words){
        System.out.println("\n---- Starting single thread analysis ----");

        // stats
        int wordCount = 0;
        long totalChar = 0;
        String longestWord = "";

        // start chronometer
        long startTime = System.currentTimeMillis();

        for (String word : words){
            if (word != null){
                wordCount++;
                totalChar+=word.length();
                if (word.length() > longestWord.length()){
                    longestWord = word;
                }
            }
        }

        long stopTime = System.currentTimeMillis();

        System.out.println("Stats:" + "\nWord count: " + wordCount + "\nTotal characters: " + totalChar);
        System.out.println("Longest word is " + longestWord + " with length " + longestWord.length() +"\n");
        System.out.println("Time analysis (single-thread): " + (stopTime-startTime) + " milliseconds.");
    }

    public void runMultiThreadAnalysis(String[] words, Integer threadNumber){
        System.out.println("\n---- Starting multi thread analysis ----");
        System.out.println("Number of threads: " + threadNumber);

        int chunkSize = words.length/threadNumber;
        Thread[] threads = new Thread[threadNumber];

        // stats - shared resources between threads
        final int[] wordCount = {0};
        final long[] totalLetters = {0};
        final String[] globalLongest = {""};

        // "lock" object - threads have to wait before accessing it
        Object lock = new Object();

        // start chronometer
        long startTime = System.currentTimeMillis();

        // each thread is running
        for (int i = 0; i < threadNumber; i++){
            final int start = i * chunkSize;
            final int end = (i == threadNumber - 1) ? words.length : (i + 1) * chunkSize;

            threads[i] = new Thread(new Runnable(){

                @Override
                public void run(){
                    long localSum = 0;
                    long localCount = 0;
                    String localLongest = "";
                    for (int j = start; j < end; j++){
                        if (words[j] != null){
                            localSum += words[j].length();
                            localCount ++;
                            if (words[j].length() > localLongest.length()){
                                localLongest = words[j];
                            }
                        }
                    }

                    // threads wait until "lock" is free
                    synchronized (lock){
                        totalLetters[0] +=localSum;
                        wordCount[0] += localCount;
                        if (localLongest.length() > globalLongest[0].length()){
                            globalLongest[0] = localLongest;
                        }
                    }
                }
            });
            threads[i].start();
        }

        try {
            for (Thread thread : threads){
                thread.join();
            }
        } catch (Exception e){
            throw new RuntimeException(e.getMessage());
        }

        // stop chronometer
        long stopTime = System.currentTimeMillis();

        System.out.println("Stats:" + "\nWord count: " + wordCount[0] + "\nTotal characters: " + totalLetters[0]);
        System.out.println("Longest word is " + globalLongest[0] + " with length " + globalLongest[0].length() +"\n");
        System.out.println("Time analysis ("+ threadNumber +" thread): " + (stopTime-startTime) + " milliseconds.");
    }
}
