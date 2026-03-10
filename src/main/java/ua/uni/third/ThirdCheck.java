package ua.uni.third;

import ua.uni.StudentRegistry;

import java.util.HashSet;
import java.util.Set;

public class ThirdCheck {
        public static void main(String[] args) {
            StudentRegistry registry = new StudentRegistry();

            Student s1 = new Student("1", "Ed", "Ed@gmail.com");
            Student s3 = new Student("3", "Nick", "Nick@gmail.com");


            System.out.println(registry.addStudent(s1)); // true
            System.out.println(registry.addStudent(s3)); // false, email вже є
            Set<Student> students = new HashSet<>();
            Student s6 = new Student("1", "example@gmail.com", "Nick");
            Student s5 = new Student("1", "example@gmail.com", "Nick");

            students.add(s5);
            students.add(s6);
            System.out.println("size is"+ students.size());

            System.out.println(registry.findById("1"));
            System.out.println(registry.containsEmail("Nick@gmail.com"));

            registry.removeById("1");
        }
    }
