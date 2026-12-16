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
public class Student {
    private String studentId;
    private String studentName;
    private Gender gender;
    private Address address;
    private Department department;
    private List<Course> registeredCourses;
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

    public boolean registerCourse(Course course) {
        if (course == null || registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.add(course);
        course.getRegisteredStudents().add(this);

        for (Assignment assignment : course.getAssignments()) {
            assignment.getScores().add(null);
        }

        return true;
    }

    public boolean dropCourse(Course course) {
        if (course == null || !registeredCourses.contains(course)) {
            return false;
        }

        registeredCourses.remove(course);
        course.getRegisteredStudents().remove(this);

        return true;
    }

    public String toSimplifiedString() {
        String deptName = (department != null) ? department.getDepartmentName() : null;
        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", departmentName='" + deptName + '\'' +
                '}';
    }

    @Override
    public String toString() {
        String coursesStr = "[";
        for (int i = 0; i < registeredCourses.size(); i++) {
            Course c = registeredCourses.get(i);
            String cDeptName = (c.getDepartment() != null) ? c.getDepartment().getDepartmentName() : null;
            coursesStr += "Course{" +
                    "courseId='" + c.getCourseId() + '\'' +
                    ", courseName='" + c.getCourseName() + '\'' +
                    ", departmentName='" + cDeptName + '\'' +
                    '}';
            if (i < registeredCourses.size() - 1) {
                coursesStr += ", ";
            }
        }
        coursesStr += "]";

        return "Student{" +
                "studentId='" + studentId + '\'' +
                ", studentName='" + studentName + '\'' +
                ", gender=" + gender +
                ", address=" + address +
                ", department=" + department +
                ", registeredCourses=" + coursesStr +
                '}';
    }
}