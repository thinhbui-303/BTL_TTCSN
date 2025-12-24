import java.util.*;

public class NaiveBayesClassifier {

    private Map<String, Integer> spamWordCount = new HashMap<>();
    private Map<String, Integer> hamWordCount = new HashMap<>();
    private int spamEmails = 0;
    private int hamEmails = 0;
    private int totalSpamWords = 0;
    private int totalHamWords = 0;
    private Set<String> vocabulary = new HashSet<>();
    //          TRAIN
    public void train(List<Email> trainingData) {
        for (Email email : trainingData) {
            String[] words = preprocess(email.getContent());
            if (email.getLabel().equalsIgnoreCase("spam")) {
                spamEmails++;
                for (String word : words) {
                    spamWordCount.put(word, spamWordCount.getOrDefault(word, 0) + 1);
                    totalSpamWords++;
                    vocabulary.add(word);
                }
            } else {
                hamEmails++;
                for (String word : words) {
                    hamWordCount.put(word, hamWordCount.getOrDefault(word, 0) + 1);
                    totalHamWords++;
                    vocabulary.add(word);
                }
            }
        }
    }

    //          CLASSIFY
   
    public String classify(String emailText) {
        String[] words = preprocess(emailText);
        double pSpam = Math.log((double) spamEmails / (spamEmails + hamEmails));
        double pHam = Math.log((double) hamEmails / (spamEmails + hamEmails));

        for (String word : words) {
            pSpam += Math.log((spamWordCount.getOrDefault(word, 0) + 1.0) /
                    (totalSpamWords + vocabulary.size()));

            pHam += Math.log((hamWordCount.getOrDefault(word, 0) + 1.0) /
                    (totalHamWords + vocabulary.size()));
        }

        return (pSpam > pHam) ? "Spam" : "Ham";
    }

    //   CLASSIFY + PROBABILITY

    public Map<String, Double> classifyWithProbability(String emailText) {
        String[] words = preprocess(emailText);
        double pSpam = Math.log((double) spamEmails / (spamEmails + hamEmails));
        double pHam  = Math.log((double) hamEmails / (spamEmails + hamEmails));

        for (String word : words) {
            pSpam += Math.log((spamWordCount.getOrDefault(word, 0) + 1.0) /
                    (totalSpamWords + vocabulary.size()));

            pHam += Math.log((hamWordCount.getOrDefault(word, 0) + 1.0) /
                    (totalHamWords + vocabulary.size()));
        }
        // Softmax để chuyển log-likelihood → xác suất (0–1)
        double max = Math.max(pSpam, pHam);
        double spamExp = Math.exp(pSpam - max);
        double hamExp  = Math.exp(pHam  - max);

        double spamProb = spamExp / (spamExp + hamExp);
        double hamProb  = hamExp  / (spamExp + hamExp);

        Map<String, Double> result = new HashMap<>();
        result.put("Spam", spamProb);
        result.put("Ham",  hamProb);
        return result;
    }

    //       PREPROCESS
    private String[] preprocess(String text) {
        return NLPUtils.preprocess(text);
    }
}
