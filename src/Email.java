public class Email {
    private String content;
    private String label;

    public Email(String content, String label) {
        this.content = content;
        this.label = label;
    }

    public String getContent() {
        return content;
    }

    public String getLabel() {
        return label;
    }
}
