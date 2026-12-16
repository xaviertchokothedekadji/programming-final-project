package org.example;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import util.Util;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@EqualsAndHashCode
public class Course {
    private String courseId;
    private String courseName;
    private double credits;
    private Department department;
    private List<Assignment> assignments;
    private List<Student> registeredStudents;
    private List<Integer> finalScores;
    private static int nextId = 1;

    public Course(String courseName, double credits, Department department) {
        String deptId = (department != null && department.getDepartmentId() != null)
                ? department.getDepartmentId()
                : "D00";
        this.courseId = String.format("C-%s-%02d", deptId, nextId++);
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

    public boolean isAssignmentWeightValid() {
        double totalWeight = 0;
        for (Assignment assignment : assignments) {
            totalWeight += assignment.getWeight();
        }
        return Math.abs(totalWeight - 100.0) < 0.0001;
    }

    public boolean registerStudent(Student student) {
        if (student == null || registeredStudents.contains(student)) {
            return false;
        }

        registeredStudents.add(student);
        if (!student.getRegisteredCourses().contains(this)) {
            student.getRegisteredCourses().add(this);
        }

        for (Assignment assignment : assignments) {
            assignment.getScores().add(null);
        }
        finalScores.add(null);

        return true;
    }

    public int[] calcStudentsAverage() {
        int[] averages = new int[registeredStudents.size()];

        for (int i = 0; i < registeredStudents.size(); i++) {
            double weightedSum = 0;
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                if (score != null) {
                    weightedSum += score * (assignment.getWeight() / 100.0);
                }
            }
            averages[i] = (int) Math.round(weightedSum);
        }

        return averages;
    }

    public boolean addAssignment(String assignmentName, double weight) {
        Assignment newAssignment = new Assignment(assignmentName, weight);
        for (int i = 0; i < registeredStudents.size(); i++) {
            newAssignment.getScores().add(null);
        }
        assignments.add(newAssignment);
        return true;
    }

    public void generateScores() {
        for (Assignment assignment : assignments) {
            assignment.generateRandomScore();
        }

        int[] averages = calcStudentsAverage();
        finalScores.clear();
        for (int avg : averages) {
            finalScores.add(avg);
        }
    }

    public void displayScores() {
        System.out.printf("Course: %s(%s)%n", courseName, courseId);

        System.out.printf("%25s", "");
        for (Assignment assignment : assignments) {
            System.out.printf("%15s", assignment.getAssignmentName());
        }
        System.out.printf("%15s%n", "Final Score");

        int[] averages = calcStudentsAverage();
        for (int i = 0; i < registeredStudents.size(); i++) {
            System.out.printf("%25s", registeredStudents.get(i).getStudentName());
            for (Assignment assignment : assignments) {
                Integer score = assignment.getScores().get(i);
                System.out.printf("%15s", (score != null) ? score : "N/A");
            }
            System.out.printf("%15d%n", averages[i]);
        }

        System.out.printf("%25s", "Average");
        for (Assignment assignment : assignments) {
            System.out.printf("%15d", (int) Math.round(assignment.calcAssignmentAvg()));
        }
        System.out.println();
    }

    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : null;
        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + deptName + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String deptName = (department != null) ? department.getDepartmentName() : null;

        String studentsStr = "[";
        for (int i = 0; i < registeredStudents.size(); i++) {
            studentsStr += registeredStudents.get(i).toSimplifiedString();
            if (i < registeredStudents.size() - 1) {
                studentsStr += ", ";
            }
        }
        studentsStr += "]";

        return "Course{" +
                "courseId='" + courseId + '\'' +
                ", courseName='" + courseName + '\'' +
                ", credits=" + credits +
                ", departmentName='" + deptName + '\'' +
                ", assignments=" + assignments +
                ", registeredStudents=" + studentsStr +
                ", isAssignmentWeightValid=" + isAssignmentWeightValid() +
                '}';
    }
}