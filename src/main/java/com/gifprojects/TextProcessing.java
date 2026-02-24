package com.gifprojects;

public class TextProcessing {
    public String[] multiplyText(String text, Integer multiplier){
        String[] words = text.split("[^a-zA-Z]+");
        String[] giantArray = new String[words.length * multiplier];
        for (int i = 0; i < multiplier; i++){
            System.arraycopy(words, 0, giantArray, i * words.length, words.length);
        }
        return giantArray;
    }
}
