package util;

import java.io.*;
import java.util.Scanner;

public class DosyaYardimcisi {

    private static final String LOG_FILE = "log.txt";

    // Dosyaya yazma (BufferedWriter)
    public static void logToFile(String message) {
        // Try-with-resources (AutoCloseable)
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(LOG_FILE, true))) {
            writer.write(DateUtils.getCurrentDateFormatted() + ": " + message);
            writer.newLine();
        } catch (IOException e) {
            System.err.println("Dosya yazma hatası: " + e.getMessage());
        }
    }

    // Dosyadan okuma (Scanner)
    public static void readLogs() {
        File file = new File(LOG_FILE);
        if (!file.exists()) {
            System.out.println("Log dosyası bulunamadı.");
            return;
        }

        try (Scanner scanner = new Scanner(file)) {
            System.out.println("SİSTEM LOGLARI");
            while (scanner.hasNextLine()) {
                String line = scanner.nextLine();
                System.out.println(line);
            }
        } catch (FileNotFoundException e) {
            System.err.println("Dosya bulunamadı: " + e.getMessage());
        }
    }
}