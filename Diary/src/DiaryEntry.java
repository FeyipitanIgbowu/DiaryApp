import java.util.ArrayList;


public class DiaryEntry {
    private int id;
    private String message;

    ArrayList<DiaryEntry> diaries = new ArrayList<>();

    public DiaryEntry(String name, String message) {
        this.message = message;
    }

    public void addEntry(String name, String message) {
        DiaryEntry newEntry = new DiaryEntry(name, message);
        diaries.add(newEntry);
    }

    public void deleteEntry(int id) {
        diaries.removeIf(entry -> entry.id == id);
    }

    public DiaryEntry getDiaryById(int id) {
        if (id >= 0 && id < diaries.size()) {
            return diaries.get(id);
        } else {
            throw new EmptyDiaryException("There is no diary with id " + id);
        }
    }

    public void editEntry(int id, String newMessage) {
        for (int count = 0; count < diaries.size(); count++) {
            DiaryEntry entry = diaries.get(count);
        }
    }
    }