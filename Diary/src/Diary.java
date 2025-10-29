import java.util.ArrayList;
        public class Diary {
            private int id;
            private String name;
            private String pin;

            private static ArrayList<Diary> diaries = new ArrayList<>();

            public Diary(String name, String pin, int id) {
                this.id = id;
                this.name = name;
                this.pin = pin;
            }

            public void createDiary(String name, String pin) {
                int newId = diaries.size() + 1;
                Diary newDiary = new Diary(name, pin, newId);
                diaries.add(newDiary);
            }

            public int getId() {
                return id;
            }

            public String getName() {
                return name;
            }

        }





