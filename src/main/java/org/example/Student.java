package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

/**
 * Class of Student
 * @author John Carlo Fabro
 */
@Getter
@Setter
@EqualsAndHashCode
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;

    @Getter
    private static int nextId = 1;

    public enum Gender {
        MALE, FEMALE
    }

    public Student(String studentName, Gender gender, Address address, Department department) {
        this.studentId = String.format("S%06d", nextId++);
        this.studentName = Util.toTitleCase(studentName);
        this.gender = gender;
        this.address = address;
        this.department = department;
        this.registeredCourses = new ArrayList<>();
    }

    public void setStudentName(String studentName) {
        this.studentName = Util.toTitleCase(studentName);
    }

    /**
     * Registers a course for a student
     * @param course the course the student wants to register
     * @return if the course is registered or not, if the course is already registered, it returns false
     */
    public boolean registerCourse(Course course) {
        if (registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.add(course);
        course.getRegisteredStudents().add(this);
        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }
        return true;
    }

    /**
     * Drops a course for a student
     * @param course the course to drop
     * @return true if dropped, false if the course was not registered
     */
    public boolean dropCourse(Course course) {
        if (!registeredCourses.contains(course)) {
            return false;
        }
        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);
        return true;
    }

    /**
     * Converts the student to a simple string
     * @return the studentId, studentName and departmentName
     */
    public String toSimplifiedString() {
        return studentId + ", " + studentName + ", " + department.getDepartmentName();
    }

    @Override
    public String toString() {
        String courses = "";
        for (Course course : registeredCourses) {
            courses += "\n    " + course.getCourseId() + ", " + course.getCourseName()
                    + ", " + course.getDepartment().getDepartmentName();
        }

        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses=[" + courses + "\n  ]" +
                '}';
    }
}
