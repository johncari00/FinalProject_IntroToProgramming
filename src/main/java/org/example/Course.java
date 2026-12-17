package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

/**
 * Class of Course
 * @author John Carlo Fabro
 */
@Getter
@EqualsAndHashCode
@Setter
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;

    @Getter
    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        this.courseId = String.format("C-%s-%02d", department.getDepartmentId(), nextId++);
        this.courseName = Util.toTitleCase(courseName);
        this.credits = credits;
        this.department = department;
        this.assignments = new ArrayList<>();
        this.registeredStudents = new ArrayList<>();
        this.finalScores = new ArrayList<>();
    }

    public void setCourseName(String courseName) {
        this.courseName = Util.toTitleCase(courseName);
    }

    /**
     * Checks if the sum of the weights of all assignments equals 100
     * @return true if its equal to 100, false if not
     */
    public boolean isAssignmentWeightValid() {
        double sum = 0;
        for (Assignment assignment : assignments) {
            sum += assignment.getWeight();
        }
        return sum == 100;
    }

    /**
     * Adds a student to the course
     * @param student the student to add
     * @return true if added, false if the student was already registered
     */
    public boolean registerStudent(Student student) {
        if (registeredStudents.contains(student)) {
            return false;
        }
        registeredStudents.add(student);
        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        finalScores.add(null);
        return true;
    }

    /**
     * Calculates the weighted average of a student
     * @return the weighted averages, in the same order as registeredStudents
     */
    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];
        for (int i = 0; i < registeredStudents.size(); i++) {
            double total = 0;
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    total += score * assignment.getWeight() / 100;
                }
            }
            averages[i] = (int) total;
        }
        return averages;
    }

    /**
     * Adds a new assignment to the course
     * @param assignmentName the assignment
     * @param weight the weight of the assignment
     * @return always true
     */
    public boolean addAssignment(String assignmentName, double weight) {
        Assignment assignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            assignment.getScores().add(null);
        }
        assignments.add(assignment);
        return true;
    }

    /**
     * Generates random scores for each assignment and student,
     * and calculates the final score for each student.
     */
    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }
        int[] averages = calcStudentsAverage();
        for (int i = 0; i < averages.length; i++) {
            finalScores.set(i, averages[i]);
        }
    }

    /**
     * Displays the scores of the course in a table
     */
    public void displayScores() {
        System.out.printf("Course: %s(%s)%n", courseName, courseId);

        System.out.printf("%-24s", "");
        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s%n", "Final Score");

        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%-24s", "        " + registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                System.out.printf("%15s", scoreToString(assignment.getScores().get(i)));
            }
            System.out.printf("%15s%n", scoreToString(finalScores.get(i)));
        }

        System.out.printf("%-24s", "        Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15d", Math.round(assignment.calcAssignmentAvg()));
        }
        System.out.println();
    }

    /**
     * Turns score into a string
     */
    private String scoreToString(Integer score) {
        return String.valueOf(score);
    }

    public String toSimplifiedString() {
        return courseId + ", " + courseName + ", " + credits + ", " + department.getDepartmentName();
    }

    @Override
    public String toString() {
        String assignmentString = "";
        for (Assignment assignment : assignments) {
            assignmentString += "\n    " + assignment;
        }

        String studentString = "";
        for (Student student : registeredStudents) {
            studentString += "\n    " + student.toSimplifiedString();
        }

        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", department='" + department.getDepartmentName() + '\'' +
                ", assignments=[" + assignmentString + "\n  ]" +
                ", registeredStudents=[" + studentString + "\n  ]" +
                ", assignmentWeightValid=" + isAssignmentWeightValid() +
                '}';
    }
}
