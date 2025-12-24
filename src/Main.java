import java.util.*;   // cần cho List, ArrayList

public class Main {
    public static void main(String[] args) {
        System.out.println("=== Naive Bayes Spam Filter Demo ===\n");

        // Bước 1: Tải dữ liệu huấn luyện và kiểm thử
        List<Email> trainingData = DataLoader.loadTrainingData();
        List<Email> testData = DataLoader.loadTestingData();

        System.out.println("Đã tải " + trainingData.size() + " email huấn luyện và " 
                           + testData.size() + " email kiểm thử.\n");

        // Bước 2: Huấn luyện mô hình
        NaiveBayesClassifier classifier = new NaiveBayesClassifier();
        classifier.train(trainingData);
        System.out.println("Huấn luyện mô hình hoàn tất.\n");

        // Bước 3: Kiểm thử mô hình
        int correct = 0;
        int total = testData.size();

        for (Email email : testData) {
            String prediction = classifier.classify(email.getContent());
            System.out.println("-----------------------------------------");
            System.out.println("Email: " + email.getContent());
            System.out.println("Thực tế: " + email.getLabel() + " | Dự đoán: " + prediction);

            if (prediction.equalsIgnoreCase(email.getLabel())) {
                correct++;
            }
        }

        // Bước 4: Tính độ chính xác
        double accuracy = (double) correct / total * 100.0;
        System.out.println("\n-----------------------------------------");
        System.out.printf("Tổng số email kiểm thử: %d\n", total);
        System.out.printf("Số dự đoán đúng: %d\n", correct);
        System.out.printf("Độ chính xác: %.2f%%\n", accuracy);
    }
}
