import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class SpamFilterModel {

    private static NaiveBayesClassifier classifier;

    public static void loadModel() {
        List<Email> trainingData = DataLoader.loadTrainingData();
        classifier = new NaiveBayesClassifier();
        classifier.train(trainingData);
    }

    public static String classify(String emailText) {
        if (classifier == null) loadModel();
        return classifier.classify(emailText);
    }
    public static Map<String, Double> classifyWithProb(String text) {
        if (classifier == null) loadModel();
        return classifier.classifyWithProbability(text);
    }
    public static Map<String, Object> evaluateForTable(String spamFolder, String hamFolder) {
    File spamDir = new File(spamFolder);
    File hamDir = new File(hamFolder);

    int TP = 0, FP = 0, FN = 0, TN = 0;

    try {
        // SPAM folder
        for (File f : spamDir.listFiles()) {
            String content = new String(java.nio.file.Files.readAllBytes(f.toPath()));
            String predicted = classify(content);

            if (predicted.equalsIgnoreCase("spam")) TP++;
            else FN++;
        }

        // HAM folder
        for (File f : hamDir.listFiles()) {
            String content = new String(java.nio.file.Files.readAllBytes(f.toPath()));
            String predicted = classify(content);

            if (predicted.equalsIgnoreCase("ham")) TN++;
            else FP++;
        }

        int total = TP + TN + FP + FN;

        double accuracy = (double)(TP + TN) / total;
        double precision = (double)TP / (TP + FP);
        double recall = (double)TP / (TP + FN);
        double f1 = 2 * precision * recall / (precision + recall);

        // Trả về dữ liệu để JTable dùng
        Map<String, Object> result = new HashMap<>();
        result.put("TP", TP);
        result.put("TN", TN);
        result.put("FP", FP);
        result.put("FN", FN);
        result.put("Accuracy", accuracy);
        result.put("Precision", precision);
        result.put("Recall", recall);
        result.put("F1", f1);

        return result;

    } catch (Exception e) {
        e.printStackTrace();
        return null;
    }
}

}
