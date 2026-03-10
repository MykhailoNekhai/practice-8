package ua.uni.third;

import org.junit.jupiter.api.Test;
import ua.uni.StudentRegistry;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNull;

class StudentRegistryTest {
    @Test
    void removeById() {
        StudentRegistry registry = new StudentRegistry();
        Student s1 = new Student("1", "example@gmail.com", "Nick");
        registry.addStudent(s1);
        registry.removeById("1");
        assertNull(registry.findById("1"));
    }
    @Test
    void removeById_shouldRemoveEmailFromSet() {
        StudentRegistry registry = new StudentRegistry();
        Student student = new Student("2", "Nick", "Nick@gmail.com");

        registry.addStudent(student);
        registry.removeById("2");

        assertFalse(registry.containsEmail("Nick@gmail.com"));
    }
}