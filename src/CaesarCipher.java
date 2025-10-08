import java.io.*;
import java.util.*;

public class CaesarCipher {
    private int shift;

    public CaesarCipher(int shift) {
        this.shift = shift % RussianAlphabet.getAlphabetSize();
    }

    public String encrypt(String text) {
        return processText(text, shift);
    }

    public String decrypt(String text) {
        return processText(text, -shift);
    }

    private String processText(String text, int shift) {
        if (text == null || text.isEmpty()) {
            return text;
        }

        StringBuilder result = new StringBuilder();

        for (char c : text.toCharArray()) {
            if (RussianAlphabet.isRussianLetter(c)) {
                boolean isUpper = Character.isUpperCase(c);
                int originalIndex = RussianAlphabet.getLetterIndex(c);
                int newIndex = (originalIndex + shift + RussianAlphabet.getAlphabetSize())
                        % RussianAlphabet.getAlphabetSize();

                char encryptedChar = RussianAlphabet.getLetterByIndex(newIndex, isUpper);
                result.append(encryptedChar);
            } else {
                result.append(c);
            }
        }

        return result.toString();
    }

    public void encryptFile(String inputFile, String outputFile) throws IOException {
        processFile(inputFile, outputFile, shift);
    }

    public void decryptFile(String inputFile, String outputFile) throws IOException {
        processFile(inputFile, outputFile, -shift);
    }

    private void processFile(String inputFile, String outputFile, int shift) throws IOException {
        File input = new File(inputFile);
        if (!input.exists()) {
            throw new FileNotFoundException("Файл не найден: " + inputFile);
        }

        try (BufferedReader reader = new BufferedReader(new FileReader(input));
             BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {

            String line;
            while ((line = reader.readLine()) != null) {
                String processedLine = processText(line, shift);
                writer.write(processedLine);
                writer.newLine();
            }
        }
    }

    public List<BruteForceResult> bruteForceDecrypt(String encryptedText) {
        List<BruteForceResult> results = new ArrayList<>();
        int alphabetSize = RussianAlphabet.getAlphabetSize();

        for (int key = 0; key < alphabetSize; key++) {
            String decryptedText = processText(encryptedText, -key);
            double score = calculateTextScore(decryptedText);
            results.add(new BruteForceResult(key, decryptedText, score));
        }

        results.sort((a, b) -> Double.compare(b.getScore(), a.getScore()));

        return results;
    }

    public void bruteForceDecryptFile(String inputFile, String outputDir) throws IOException {
        File input = new File(inputFile);
        if (!input.exists()) {
            throw new FileNotFoundException("Файл не найден: " + inputFile);
        }

        // Читаем весь файл
        StringBuilder content = new StringBuilder();
        try (BufferedReader reader = new BufferedReader(new FileReader(input))) {
            String line;
            while ((line = reader.readLine()) != null) {
                content.append(line).append("\n");
            }
        }

        List<BruteForceResult> results = bruteForceDecrypt(content.toString());

        File outputDirectory = new File(outputDir);
        if (!outputDirectory.exists()) {
            outputDirectory.mkdirs();
        }

        for (int i = 0; i < Math.min(5, results.size()); i++) {
            BruteForceResult result = results.get(i);
            String outputFile = outputDir + File.separator +
                    "decrypted_key_" + result.getKey() + "_score_" +
                    String.format("%.2f", result.getScore()) + ".txt";

            try (BufferedWriter writer = new BufferedWriter(new FileWriter(outputFile))) {
                writer.write(result.getDecryptedText());
            }
        }

        String reportFile = outputDir + File.separator + "brute_force_report.txt";
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(reportFile))) {
            writer.write("Brute Force Report\n");
            writer.write("==================\n\n");

            for (int i = 0; i < Math.min(10, results.size()); i++) {
                BruteForceResult result = results.get(i);
                writer.write(String.format("Key: %2d | Score: %6.2f\n",
                        result.getKey(), result.getScore()));
                writer.write("Text: " + result.getDecryptedText().substring(0,
                        Math.min(100, result.getDecryptedText().length())) + "...\n");
                writer.write("---\n");
            }
        }
    }

    private double calculateTextScore(String text) {
        if (text == null || text.isEmpty()) {
            return 0.0;
        }

        double score = 0.0;
        int russianLetterCount = 0;
        int totalLetters = 0;

        Map<Character, Integer> textFrequencies = new HashMap<>();
        for (char c : text.toLowerCase().toCharArray()) {
            if (RussianAlphabet.isRussianLetter(c)) {
                textFrequencies.put(c, textFrequencies.getOrDefault(c, 0) + 1);
                russianLetterCount++;
            }
            if (Character.isLetter(c)) {
                totalLetters++;
            }
        }

        if (totalLetters > 0) {
            double russianRatio = (double) russianLetterCount / totalLetters;
            score += russianRatio * 100;
        }

        if (russianLetterCount > 0) {
            Map<Character, Double> expectedFrequencies = RussianAlphabet.getLetterFrequencies();
            for (Map.Entry<Character, Double> entry : expectedFrequencies.entrySet()) {
                char letter = entry.getKey();
                double expectedFreq = entry.getValue();
                double actualFreq = (double) textFrequencies.getOrDefault(letter, 0) / russianLetterCount;
                double diff = Math.abs(expectedFreq - actualFreq);
                score += (1.0 - diff) * 10;
            }
        }

        score += countCommonRussianWords(text) * 5;

        int nonRussianLetters = 0;
        for (char c : text.toCharArray()) {
            if (Character.isLetter(c) && !RussianAlphabet.isRussianLetter(c)) {
                nonRussianLetters++;
            }
        }
        if (text.length() > 0) {
            double nonRussianRatio = (double) nonRussianLetters / text.length();
            score -= nonRussianRatio * 200;
        }

        return Math.max(0, score);
    }

    private int countCommonRussianWords(String text) {
        String lowerText = text.toLowerCase();
        String[] commonWords = {
                "и", "в", "не", "на", "я", "быть", "он", "с", "что", "а",
                "по", "это", "она", "как", "мы", "к", "но", "они", "вы", "ты",
                "у", "же", "за", "бы", "из", "вот", "от", "мой", "до", "о",
                "если", "уже", "нет", "да", "там", "когда", "все", "он", "еще",
                "для", "то", "мне", "было", "время", "со", "under", "или", "ли"
        };

        int count = 0;
        for (String word : commonWords) {
            if (lowerText.contains(" " + word + " ") ||
                    lowerText.startsWith(word + " ") ||
                    lowerText.endsWith(" " + word) ||
                    lowerText.equals(word)) {
                count++;
            }
        }
        return count;
    }

    public int getShift() {
        return shift;
    }

    public void setShift(int shift) {
        this.shift = shift % RussianAlphabet.getAlphabetSize();
    }

    public static class BruteForceResult {
        private final int key;
        private final String decryptedText;
        private final double score;

        public BruteForceResult(int key, String decryptedText, double score) {
            this.key = key;
            this.decryptedText = decryptedText;
            this.score = score;
        }

        public int getKey() {
            return key;
        }

        public String getDecryptedText() {
            return decryptedText;
        }

        public double getScore() {
            return score;
        }

        @Override
        public String toString() {
            return String.format("Key: %d, Score: %.2f%nText: %s",
                    key, score,
                    decryptedText.length() > 100 ?
                            decryptedText.substring(0, 100) + "..." : decryptedText);
        }
    }
}
