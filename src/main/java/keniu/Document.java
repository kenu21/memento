package keniu;

public class Document {
    private StringBuilder text = new StringBuilder();

    public void appendText(String otherText) {
        text.append(otherText);
    }

    public void deleteText() {
        if (!text.isEmpty()) {
            text.deleteCharAt(text.length() - 1);
        }
    }

    public Memento save() {
        return new Memento(text.toString());
    }

    public void restore(Memento memento) {
        this.text = new StringBuilder(memento.text);
    }

    public static class Memento {
        private String text;

        private Memento(String text) {
            this.text = text;
        }
    }

    @Override
    public String toString() {
        return "Document{" +
                "text=" + text +
                '}';
    }
}
