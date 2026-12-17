package org.example;

import org.junit.Assert;
import org.junit.Test;

public class StudentTest {

    @Test
    public void testRegisterCourse() {
        Department dept = new Department("Computer Science");
        Address addr = new Address(10, "Rue Saint-Denis", "Montreal", Address.Province.QC, "H2X3K8");
        Student student = new Student("alice smith", Student.Gender.FEMALE, addr, dept);
        Course course = new Course("Programming 1", 3.0, dept);
        course.addAssignment("Exam 1", 100.0);

        Assert.assertTrue(student.registerCourse(course));
        Assert.assertTrue(student.getRegisteredCourses().contains(course));
        Assert.assertTrue(course.getRegisteredStudents().contains(student));
        Assert.assertEquals(1, course.getAssignments().get(0).getScores().size());

        Assert.assertFalse(student.registerCourse(course));
    }

    @Test
    public void testDropCourse() {
        Department dept = new Department("Computer Science");
        Address addr = new Address(10, "Rue Saint-Denis", "Montreal", Address.Province.QC, "H2X3K8");
        Student student = new Student("bob martin", Student.Gender.MALE, addr, dept);
        Course course = new Course("Programming 1", 3.0, dept);

        Assert.assertFalse(student.dropCourse(course));

        student.registerCourse(course);
        Assert.assertTrue(student.dropCourse(course));
        Assert.assertFalse(student.getRegisteredCourses().contains(course));
        Assert.assertFalse(course.getRegisteredStudents().contains(student));
    }

    @Test
    public void testSetStudentNameTitleCase() {
        Department dept = new Department("Math");
        Address addr = new Address(10, "Rue Saint-Denis", "Montreal", Address.Province.QC, "H2X3K8");
        Student student = new Student("john doe", Student.Gender.MALE, addr, dept);

        Assert.assertEquals("John Doe", student.getStudentName());
        student.setStudentName("jAnE dOe");
        Assert.assertEquals("Jane Doe", student.getStudentName());
    }
}
