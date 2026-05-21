package readability;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class Main {

    public static void main(String[] args) {

        Map<Integer, GradeInfo> gradeMap = createMap();

        StringBuilder list = new StringBuilder();

        Scanner scanner = new Scanner(System.in);
//        String file = scanner.nextLine();

        String file = args[0];

        try (BufferedReader bufferedReader = new BufferedReader(new FileReader(file))) {

            System.out.println("The text is:");

            String line;

            while ((line = bufferedReader.readLine()) != null) {
                System.out.println(line);
                list.append(line);

            }

        } catch (IOException exception) {
            exception.printStackTrace();
            return;
        }

        String[] sentences = list.toString().split("[.?!]+");

        int syllablesCount = 0;
        int wordsCount = 0;
        int polysyllablesCount = 0;

        for (String sentence : sentences) {

            sentence = sentence.trim();

            if (sentence.isEmpty()) {
                continue;
            }

            for (String word : sentence.split("[\\s+]")) {

                int count = countSyllables(word);

                syllablesCount += count;

                if (count >= 3) {
                    polysyllablesCount++;
                }

            }

            wordsCount += sentence.split("[\\s+]").length;

        }

        int sentenceCount = sentences.length;

        int charactersCount = list.toString().replaceAll("[ \n\t]", "").length();

        System.out.println("");
        System.out.println("Words: " + wordsCount);
        System.out.println("Sentences: " + sentenceCount);
        System.out.println("Characters: " + charactersCount);
        System.out.println("Syllables: " + syllablesCount);
        System.out.println("Polysyllables: " + polysyllablesCount);
        System.out.print("Enter the score you want to calculate (ARI, FK, SMOG, CL, all): ");

        String scoreString = scanner.nextLine();
//        String scoreString = "all";

        System.out.println("");

        double ARICount = calcARI(charactersCount, wordsCount, sentenceCount);
        double FKCount = calcFK(wordsCount, sentenceCount, syllablesCount);
        double SMOGCount = calcSMOG(polysyllablesCount, sentenceCount);
        double CLCount = calcCL(charactersCount, wordsCount, sentenceCount);

        switch (scoreString) {
            case "ARI":
                System.out.println(String.format("Automated Readability Index: %.2f (about %d-year-olds).", ARICount,  (int) Math.ceil(ARICount) + 5));
                break;
            case "FK":
                System.out.println(String.format("Flesch–Kincaid readability tests: %.2f (about %d-year-olds).", FKCount, (int) Math.ceil(FKCount) + 5));
                break;
            case "SMOG":
                System.out.println(String.format("Simple Measure of Gobbledygook: %.2f (about %d-year-olds).", SMOGCount, (int) Math.ceil(SMOGCount) + 5));
                break;
            case "CL":
                System.out.println(String.format("Coleman–Liau index: %.2f (about %d-year-olds).", CLCount, (int) Math.ceil(CLCount) + 5));
                break;
            case "all":
                System.out.println(String.format("Automated Readability Index: %.2f (about %d-year-olds).", ARICount,  (int) Math.ceil(ARICount) + 5));
                System.out.println(String.format("Flesch–Kincaid readability tests: %.2f (about %d-year-olds).", FKCount, (int) Math.ceil(FKCount) + 5));
                System.out.println(String.format("Simple Measure of Gobbledygook: %.2f (about %d-year-olds).", SMOGCount, (int) Math.ceil(SMOGCount) + 5));
                System.out.println(String.format("Coleman–Liau index: %.2f (about %d-year-olds).", CLCount, (int) Math.ceil(CLCount) + 5));
                break;
        }

        double average = (double) (Math.ceil(ARICount) + 5 + Math.ceil(FKCount) + 5 + Math.ceil(SMOGCount) + 5 + Math.ceil(CLCount) + 5) / 4;

        System.out.println("");
        System.out.println(String.format("This text should be understood in average by %.2f-year-olds.", average));

    }

    static double calcARI(int charactersCount, int wordsCount, int sentenceCount) {

        return 4.71 * charactersCount / wordsCount + 0.5 * wordsCount / sentenceCount - 21.43;

    }

    static double calcFK(int wordsCount, int sentenceCount, int syllablesCount) {

        return 0.39 * ((double) wordsCount/sentenceCount) + 11.8 * ((double) syllablesCount/wordsCount) - 15.59;

    }

    static double calcSMOG(int polysyllablesCount, int sentenceCount){

        return 1.043 * Math.sqrt(polysyllablesCount  * ((double) 30 / sentenceCount)) + 3.1291;

    }

    static double calcCL(int charactersCount, int wordsCount, int sentenceCount){
        return 0.0588 * ((double) charactersCount / wordsCount) * 100 - 0.296 * ((double) sentenceCount / wordsCount) * 100 - 15.8;
    }

    static int countSyllables(String wordStr) {

        String word = wordStr.toLowerCase().replaceAll("[^a-z]", "");

        Matcher matcher = Pattern.compile("[aeiouy]+").matcher(word);

        int wordSyllables = 0;

        while (matcher.find()) {
            wordSyllables++;
        }

        if (word.endsWith("e")) {
            wordSyllables--;
        }

        if (wordSyllables <= 0) {
            wordSyllables = 1;
        }

        return wordSyllables;

    }

    static  Map<Integer, GradeInfo> createMap(){

        Map<Integer, GradeInfo> gradeMap = new TreeMap<>();
        gradeMap.put(1,  new GradeInfo(5,  6,  "Kindergarten"));
        gradeMap.put(2,  new GradeInfo(6,  7,  "First Grade"));
        gradeMap.put(3,  new GradeInfo(7,  8,  "Second Grade"));
        gradeMap.put(4,  new GradeInfo(8,  9,  "Third Grade"));
        gradeMap.put(5,  new GradeInfo(9,  10, "Fourth Grade"));
        gradeMap.put(6,  new GradeInfo(10, 11, "Fifth Grade"));
        gradeMap.put(7,  new GradeInfo(11, 12, "Sixth Grade"));
        gradeMap.put(8,  new GradeInfo(12, 13, "Seventh Grade"));
        gradeMap.put(9,  new GradeInfo(13, 14, "Eighth Grade"));
        gradeMap.put(10, new GradeInfo(14, 15, "Ninth Grade"));
        gradeMap.put(11, new GradeInfo(15, 16, "Tenth Grade"));
        gradeMap.put(12, new GradeInfo(16, 17, "Eleventh Grade"));
        gradeMap.put(13, new GradeInfo(17, 18, "Twelfth Grade"));
        gradeMap.put(14, new GradeInfo(18, 22, "College student"));

        return gradeMap;

    }

}


class GradeInfo{

    int ageMin;
    int ageMax;
    String gradeLevel;

    GradeInfo(int ageMin, int ageMax, String gradeLevel) {
        this.ageMin = ageMin;
        this.ageMax = ageMax;
        this.gradeLevel = gradeLevel;
    }

    @Override
    public String toString() {
        return String.format("%d - %d - %s", ageMin, ageMax, gradeLevel);
    }

}
