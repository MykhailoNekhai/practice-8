package ua.uni;

import ua.uni.third.Student;

import java.util.*;

public class StudentRegistry {

    private final List<Student> students = new ArrayList<>();
    private final Set<String> emails = new HashSet<>();
    private final Map<String, Student> studentsById = new HashMap<>();

    public boolean addStudent(Student student) {

        if (student == null || student.getId() == null || student.getEmail() == null) {
            return false;
        }

        if (studentsById.containsKey(student.getId())) {
            return false;
        }

        if (emails.contains(student.getEmail())) {
            return false;
        }

        students.add(student);
        emails.add(student.getEmail());
        studentsById.put(student.getId(), student);

        return true;
    }

    public Student findById(String id) {
        return studentsById.get(id);
    }


    public boolean containsEmail(String email) {
        return emails.contains(email);
    }

    public boolean removeById(String id) {
        Student removed = studentsById.remove(id);

        if (removed == null) {
            return false;
        }

        students.remove(removed);
        emails.remove(removed.getEmail());

        return true;
    }
}
