package studentregistration;

import java.util.ArrayList;
import java.util.List;

/**
 * In-memory storage for the students.
 * Keeping the data in a separate class means the window only
 * worries about drawing components and reacting to clicks.
 */
public class StudentStore {

    private final List<Student> students = new ArrayList<>();
    private int nextId;

    public StudentStore() {
        seed();
    }

    private void seed() {
        students.add(new Student(2431081, "Mohamed Esawy Mohamed", 20,
                "benmahfouz767@gmail.com", "01555677945"));
        students.add(new Student(2431082, "Ahmed Samy Hassan", 21,
                "ahmed.samy@example.com", "01012345678"));
        students.add(new Student(2431083, "Sara Khaled Mahmoud", 19,
                "sara.khaled@example.com", "01123456789"));
        students.add(new Student(2431084, "Omar Tarek Ali", 22,
                "omar.tarek@example.com", "01234567890"));
        students.add(new Student(2431085, "Nourhan Adel Ibrahim", 20,
                "nourhan.adel@example.com", "01509876543"));
        nextId = 2431086;
    }

    public List<Student> all() {
        return students;
    }

    public int size() {
        return students.size();
    }

    /** Creates a student with the next free ID and returns it. */
    public Student add(String name, int age, String email, String phone) {
        Student created = new Student(nextId++, name, age, email, phone);
        students.add(created);
        return created;
    }

    /** Replaces the student at the given list position, keeping the same ID. */
    public void update(int index, String name, int age, String email, String phone) {
        int id = students.get(index).id();
        students.set(index, new Student(id, name, age, email, phone));
    }

    public Student remove(int index) {
        return students.remove(index);
    }
}
