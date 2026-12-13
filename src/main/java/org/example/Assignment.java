package org.example;

import lombok.Getter;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

/**
 * Class of Assignment
 * @author John Carlo Fabro
 */
@Getter
public class Assignment {
    private String assignmentId;
    private String assignmentName;
    private double weight;
    private List<Integer> scores;

    @Getter
    private static int nextId = 1;

    public Assignment(String assignmentName, double weight) {
        this.assignmentId = String.format("A%02d", nextId++);
        this.assignmentName = assignmentName;
        this.scores = new ArrayList<>();
        this.weight = weight;
    }

    /**
     * Calculates the average score for the assignment.
     * @return the average score for the assignment
     */
    public double calcAssignmentAvg() {
        double sum = 0;
        int num = 0;
        for (Integer score : scores) {
            if (score != null) {
                sum += score;
                num++;
            }
        }
        if (num == 0) {
            return 0;
        }
        return sum / num;
    }
    public void generateRandomScore() {
        Random random = new Random();

        for (int i = 0; i < scores.size(); i++) {
            int number = random.nextInt(11);

            int score = switch (number) {
                case 0 -> random.nextInt(60);
                case 1, 2 -> 60 + random.nextInt(10);
                case 3, 4 -> 70 + random.nextInt(10);
                case 5, 6, 7, 8 -> 80 + random.nextInt(10);
                default -> 90 + random.nextInt(11);
            };

            scores.set(i, score);
        }
    }

    @Override
    public String toString() {
        return "Assignment{" +
                "assignmentId='" + assignmentId + '\'' +
                ", assignmentName='" + assignmentName + '\'' +
                ", weight=" + weight +
                '}';
    }
}
