import java.io.*;
import java.util.*;


public class CaesarCipherApp {
    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("=== Шифр Цезаря ===");
        System.out.println("Программа для шифрования и дешифрования текста");

        while (true) {
            printMenu();
            int choice = getIntInput("Выберите действие: ");

            try {
                switch (choice) {
                    case 1:
                        encryptText();
                        break;
                    case 2:
                        decryptText();
                        break;
                    case 3:
                        encryptFile();
                        break;
                    case 4:
                        decryptFile();
                        break;
                    case 5:
                        bruteForceDecryptFile();
                        break;
                    case 6:
                        bruteForceDecryptText();
                        break;
                    case 0:
                        System.out.println("Выход из программы...");
                        return;
                    default:
                        System.out.println("Неверный выбор!");
                }
            } catch (Exception e) {
                System.out.println("Ошибка: " + e.getMessage());
            }

            System.out.println("\nНажмите Enter для продолжения...");
            scanner.nextLine();
        }
    }

    private static void printMenu() {
        System.out.println("\n=== Главное меню ===");
        System.out.println("1. Зашифровать текст");
        System.out.println("2. Расшифровать текст (с ключом)");
        System.out.println("3. Зашифровать файл");
        System.out.println("4. Расшифровать файл (с ключом)");
        System.out.println("5. Brute force расшифровка файла");
        System.out.println("6. Brute force расшифровка текста");
        System.out.println("0. Выход");
    }

    private static void encryptText() {
        System.out.println("\n=== Шифрование текста ===");
        String text = getStringInput("Введите текст для шифрования: ");
        int key = getIntInput("Введите ключ шифрования (0-32): ");

        if (!CipherValidator.validateKey(key)) {
            System.out.println("Неверный ключ! Должен быть от 0 до 32.");
            return;
        }

        CaesarCipher cipher = new CaesarCipher(key);
        String encrypted = cipher.encrypt(text);

        System.out.println("\nЗашифрованный текст:");
        System.out.println(encrypted);
    }

    private static void decryptText() {
        System.out.println("\n=== Дешифрование текста ===");
        String text = getStringInput("Введите текст для дешифрования: ");
        int key = getIntInput("Введите ключ дешифрования: ");

        if (!CipherValidator.validateKey(key)) {
            System.out.println("Неверный ключ! Должен быть от 0 до 32.");
            return;
        }

        CaesarCipher cipher = new CaesarCipher(key);
        String decrypted = cipher.decrypt(text);

        System.out.println("\nРасшифрованный текст:");
        System.out.println(decrypted);
    }

    private static void encryptFile() throws IOException {
        System.out.println("\n=== Шифрование файла ===");
        String inputFile = getStringInput("Введите путь к исходному файлу: ");
        String outputFile = getStringInput("Введите путь для сохранения зашифрованного файла: ");
        int key = getIntInput("Введите ключ шифрования (0-32): ");

        if (!CipherValidator.validateFile(inputFile)) {
            System.out.println("Исходный файл не найден или недоступен!");
            return;
        }

        if (!CipherValidator.validateKey(key)) {
            System.out.println("Неверный ключ! Должен быть от 0 до 32.");
            return;
        }

        CaesarCipher cipher = new CaesarCipher(key);
        cipher.encryptFile(inputFile, outputFile);

        System.out.println("Файл успешно зашифрован!");
        System.out.println("Результат сохранен в: " + outputFile);
    }

    private static void decryptFile() throws IOException {
        System.out.println("\n=== Дешифрование файла ===");
        String inputFile = getStringInput("Введите путь к зашифрованному файлу: ");
        String outputFile = getStringInput("Введите путь для сохранения расшифрованного файла: ");
        int key = getIntInput("Введите ключ дешифрования: ");

        if (!CipherValidator.validateFile(inputFile)) {
            System.out.println("Зашифрованный файл не найден или недоступен!");
            return;
        }

        if (!CipherValidator.validateKey(key)) {
            System.out.println("Неверный ключ! Должен быть от 0 до 32.");
            return;
        }

        CaesarCipher cipher = new CaesarCipher(key);
        cipher.decryptFile(inputFile, outputFile);

        System.out.println("Файл успешно расшифрован!");
        System.out.println("Результат сохранен в: " + outputFile);
    }

    private static void bruteForceDecryptFile() throws IOException {
        System.out.println("\n=== Brute Force расшифровка файла ===");
        String inputFile = getStringInput("Введите путь к зашифрованному файлу: ");
        String outputDir = getStringInput("Введите путь для сохранения результатов: ");

        if (!CipherValidator.validateFile(inputFile)) {
            System.out.println("Зашифрованный файл не найден или недоступен!");
            return;
        }

        if (!CipherValidator.validateOutputDirectory(outputDir)) {
            System.out.println("Невозможно создать или использовать указанную директорию!");
            return;
        }

        CaesarCipher cipher = new CaesarCipher(0); // ключ не важен для brute force
        System.out.println("Выполняется brute force атака...");

        cipher.bruteForceDecryptFile(inputFile, outputDir);

        System.out.println("Brute force завершен!");
        System.out.println("Результаты сохранены в: " + outputDir);
        System.out.println("Лучшие варианты сохранены в отдельных файлах.");
    }

    private static void bruteForceDecryptText() {
        System.out.println("\n=== Brute Force расшифровка текста ===");
        String text = getStringInput("Введите зашифрованный текст: ");

        CaesarCipher cipher = new CaesarCipher(0);
        List<CaesarCipher.BruteForceResult> results = cipher.bruteForceDecrypt(text);

        System.out.println("\nТоп-5 наиболее вероятных вариантов:");
        System.out.println("=====================================");

        for (int i = 0; i < Math.min(5, results.size()); i++) {
            CaesarCipher.BruteForceResult result = results.get(i);
            System.out.println("\n" + (i + 1) + ". " + result);
            System.out.println("-------------------------------------");
        }
    }

    private static String getStringInput(String prompt) {
        System.out.print(prompt);
        return scanner.nextLine();
    }

    private static int getIntInput(String prompt) {
        while (true) {
            try {
                System.out.print(prompt);
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Пожалуйста, введите целое число!");
            }
        }
    }
}