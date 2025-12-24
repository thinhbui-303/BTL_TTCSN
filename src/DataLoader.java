import java.io.*;
import java.util.*;

public class DataLoader {

    // Hàm đọc dữ liệu từ một file txt, mỗi dòng là một email
    public static List<Email> loadFromFile(String filePath, String label) {
        List<Email> emails = new ArrayList<>();
        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            while ((line = br.readLine()) != null) {
                line = line.trim();
                if (!line.isEmpty()) { // bỏ qua dòng trống
                    emails.add(new Email(line, label));
                }
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
        return emails;
    }

    // Dữ liệu huấn luyện
    public static List<Email> loadTrainingData() {
        List<Email> all = new ArrayList<>();
        all.addAll(loadFromFile("dataset/train/spam/spam_emails.txt", "spam"));
        all.addAll(loadFromFile("dataset/train/ham/ham_emails.txt", "ham"));
        return all;
    }

    // Dữ liệu kiểm thử
    public static List<Email> loadTestingData() {
        List<Email> all = new ArrayList<>();
        all.addAll(loadFromFile("dataset/test/spam/spam_test.txt", "spam"));
        all.addAll(loadFromFile("dataset/test/ham/ham_test.txt", "ham"));
        return all;
    }
}
