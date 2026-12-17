package org.example;

import org.junit.Assert;
import org.junit.Test;

import java.util.Arrays;

public class CourseTest {

    @Test
    public void testIsAssignmentWeightValid() {
        Department dept = new Department("Computer Science");
        Course course = new Course("programming 1", 3.0, dept);

        course.addAssignment("Assignment 1", 40.0);
        Assert.assertFalse(course.isAssignmentWeightValid());

        course.addAssignment("Exam 1", 60.0);
        Assert.assertTrue(course.isAssignmentWeightValid());
    }

    @Test
    public void testRegisterStudentAndAddAssignment() {
        Department dept = new Department("Computer Science");
        Course course = new Course("programming 1", 3.0, dept);
        Address addr = new Address(10, "Rue Saint-Denis", "Montreal", Address.Province.QC, "H2X3K8");
        Student student = new Student("alice smith", Student.Gender.FEMALE, addr, dept);

        course.addAssignment("Assignment 1", 50.0);
        Assert.assertTrue(course.registerStudent(student));
        Assert.assertFalse(course.registerStudent(student));

        Assert.assertEquals(1, course.getRegisteredStudents().size());
        Assert.assertEquals(1, course.getFinalScores().size());
        Assert.assertEquals(1, course.getAssignments().get(0).getScores().size());
    }

    @Test
    public void testCalcStudentsAverage() {
        Department dept = new Department("Computer Science");
        Course course = new Course("programming 1", 3.0, dept);
        Address addr = new Address(10, "Rue Saint-Denis", "Montreal", Address.Province.QC, "H2X3K8");

        Student s1 = new Student("Ethan Collins", Student.Gender.MALE, addr, dept);
        Student s2 = new Student("Lucas Bennett", Student.Gender.MALE, addr, dept);

        course.addAssignment("Assignment 1", 40.0);
        course.addAssignment("Exam 1", 60.0);

        course.registerStudent(s1);
        course.registerStudent(s2);

        course.getAssignments().get(0).setScores(Arrays.asList(80, 90));
        course.getAssignments().get(1).setScores(Arrays.asList(90, 70));

        int[] expectedAverages = {86, 78};
        Assert.assertArrayEquals(expectedAverages, course.calcStudentsAverage());
    }
}
