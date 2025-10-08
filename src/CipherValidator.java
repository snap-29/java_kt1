import java.io.File;

public class CipherValidator {

    public static boolean validateKey(int key) {
        return key >= 0 && key < RussianAlphabet.getAlphabetSize();
    }

    public static boolean validateFile(String filePath) {
        if (filePath == null || filePath.trim().isEmpty()) {
            return false;
        }

        File file = new File(filePath);
        return file.exists() && file.isFile() && file.canRead();
    }

    public static boolean validateOutputDirectory(String dirPath) {
        if (dirPath == null || dirPath.trim().isEmpty()) {
            return false;
        }

        File dir = new File(dirPath);
        if (!dir.exists()) {
            return dir.mkdirs();
        }

        return dir.isDirectory() && dir.canWrite();
    }

    public static String getFileExtension(String fileName) {
        if (fileName == null || !fileName.contains(".")) {
            return "";
        }
        return fileName.substring(fileName.lastIndexOf("."));
    }
}