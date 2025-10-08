import java.util.*;

public class RussianAlphabet {
    private static final String RUSSIAN_LETTERS = "абвгдеёжзийклмнопрстуфхцчшщъыьэюя";
    private static final String PUNCTUATION = ".,!?;:-()\"' ";
    private static final Map<Character, Double> LETTER_FREQUENCIES = new HashMap<>();

    static {
        LETTER_FREQUENCIES.put('о', 0.1097);
        LETTER_FREQUENCIES.put('е', 0.0845);
        LETTER_FREQUENCIES.put('а', 0.0801);
        LETTER_FREQUENCIES.put('и', 0.0735);
        LETTER_FREQUENCIES.put('н', 0.0670);
        LETTER_FREQUENCIES.put('т', 0.0626);
        LETTER_FREQUENCIES.put('с', 0.0547);
        LETTER_FREQUENCIES.put('р', 0.0473);
        LETTER_FREQUENCIES.put('в', 0.0454);
        LETTER_FREQUENCIES.put('л', 0.0440);
        LETTER_FREQUENCIES.put('к', 0.0349);
        LETTER_FREQUENCIES.put('м', 0.0321);
        LETTER_FREQUENCIES.put('д', 0.0298);
        LETTER_FREQUENCIES.put('п', 0.0281);
        LETTER_FREQUENCIES.put('у', 0.0262);
        LETTER_FREQUENCIES.put('я', 0.0201);
        LETTER_FREQUENCIES.put('ы', 0.0190);
        LETTER_FREQUENCIES.put('ь', 0.0174);
        LETTER_FREQUENCIES.put('г', 0.0170);
        LETTER_FREQUENCIES.put('з', 0.0165);
        LETTER_FREQUENCIES.put('б', 0.0159);
        LETTER_FREQUENCIES.put('ч', 0.0144);
        LETTER_FREQUENCIES.put('й', 0.0121);
        LETTER_FREQUENCIES.put('х', 0.0097);
        LETTER_FREQUENCIES.put('ж', 0.0094);
        LETTER_FREQUENCIES.put('ш', 0.0073);
        LETTER_FREQUENCIES.put('ю', 0.0064);
        LETTER_FREQUENCIES.put('ц', 0.0048);
        LETTER_FREQUENCIES.put('щ', 0.0036);
        LETTER_FREQUENCIES.put('э', 0.0032);
        LETTER_FREQUENCIES.put('ф', 0.0026);
        LETTER_FREQUENCIES.put('ъ', 0.0004);
        LETTER_FREQUENCIES.put('ё', 0.0004);
    }

    public static boolean isRussianLetter(char c) {
        return RUSSIAN_LETTERS.indexOf(Character.toLowerCase(c)) != -1;
    }

    public static boolean isPunctuation(char c) {
        return PUNCTUATION.indexOf(c) != -1 || Character.isWhitespace(c);
    }

    public static int getLetterIndex(char c) {
        return RUSSIAN_LETTERS.indexOf(Character.toLowerCase(c));
    }

    public static char getLetterByIndex(int index, boolean isUpper) {
        int normalizedIndex = (index % RUSSIAN_LETTERS.length() + RUSSIAN_LETTERS.length()) % RUSSIAN_LETTERS.length();
        char letter = RUSSIAN_LETTERS.charAt(normalizedIndex);
        return isUpper ? Character.toUpperCase(letter) : letter;
    }

    public static int getAlphabetSize() {
        return RUSSIAN_LETTERS.length();
    }

    public static Map<Character, Double> getLetterFrequencies() {
        return new HashMap<>(LETTER_FREQUENCIES);
    }

    public static String getAlphabet() {
        return RUSSIAN_LETTERS;
    }
}