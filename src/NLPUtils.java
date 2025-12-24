import opennlp.tools.tokenize.SimpleTokenizer;
import java.util.*;

public class NLPUtils {

    private static final Set<String> STOPWORDS = new HashSet<>(Arrays.asList(
            "a","an","the","is","are","to","in","on","for",
            "of","and","or","with","that","this","it","you",
            "your","from","by","be","at","as","have","has"
    ));

    // Hàm tiền xử lý bằng NLP
    public static String[] preprocess(String text) {

        // Chuyển về chữ thường
        text = text.toLowerCase().replaceAll("[^a-z ]", " ");

        // Tách từ bằng tokenizer của OpenNLP
        SimpleTokenizer tokenizer = SimpleTokenizer.INSTANCE;
        String[] tokens = tokenizer.tokenize(text);

        // Loại stopwords
        List<String> clean = new ArrayList<>();
        for (String w : tokens) {
            if (!STOPWORDS.contains(w) && w.trim().length() > 1) {
                clean.add(w);
            }
        }
        return clean.toArray(new String[0]);
    }
}
