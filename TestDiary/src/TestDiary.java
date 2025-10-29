import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class TestDiary {
    private Diary diary;
    private DiaryEntry diaryEntry;

    @BeforeEach
    public void setUp() {
        diary = new Diary("Name", "1234", 1);
        diaryEntry = new DiaryEntry("Name", "1234");
    }
    @Test
    public void testThatYouCanCreateDiary(){
        diary.createDiary("Feyi", "1234");
    }

    @Test
    public void testThatYouCanAddEntry(){
        diary.createDiary("Feyi", "1234");
        diaryEntry.addEntry("Name", "Message");
    }


    @Test
    public void testThatYouCanDeleteEntry(){
        diary.createDiary("Feyi", "1234");
        diaryEntry.addEntry("Name", "Message");

        diaryEntry.deleteEntry(0);
        assertThrows(EmptyDiaryException.class, () ->
        diaryEntry.getDiaryById(0));
    }

    @Test
    public void testThatYouCanEditEntry(){
        diary.createDiary("Feyi", "1234");
        diaryEntry.addEntry("Name", "Message");


    }
}
