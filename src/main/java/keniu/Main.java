package keniu;

public class Main {
    public static void main(String[] args) {
        Document document = new Document();
        document.appendText("Hello1");
        Caretaker caretaker = new Caretaker();
        caretaker.saveToList(document);
        System.out.println(document);
        document.deleteText();
        System.out.println(document);
        caretaker.undo(document);
        System.out.println(document);
    }
}
