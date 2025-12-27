package keniu;

import java.util.ArrayList;
import java.util.List;

public class Caretaker {
    private List<Document.Memento> mementos = new ArrayList<>();

    public void saveToList(Document document) {
        mementos.add(document.save());
    }

    public void undo(Document document) {
        if (!mementos.isEmpty()) {
            Document.Memento memento = mementos.removeLast();
            document.restore(memento);
        }
    }
}
