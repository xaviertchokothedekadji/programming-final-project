package org.example;

public class Main {
    public static void main(String[] args) {
        Department csDept = new Department("computer science");

        Course prog1 = new Course("programming 1", 3.0, csDept);
        prog1.addAssignment("Assignment01", 10);
        prog1.addAssignment("Assignment02", 10);
        prog1.addAssignment("Assignment03", 10);
        prog1.addAssignment("Exam01", 30);
        prog1.addAssignment("Exam02", 40);

        Address addr1 = new Address(123, "Rue Sainte-Catherine", "Montreal", Address.Province.QC, "H3B1A7");
        Address addr2 = new Address(456, "Boulevard Saint-Laurent", "Montreal", Address.Province.QC, "H2T1R8");
        Address addr3 = new Address(789, "Avenue du Parc", "Montreal", Address.Province.QC, "H2V4E7");

        Student s1 = new Student("ethan collins", Student.Gender.MALE, addr1, csDept);
        Student s2 = new Student("lucas bennett", Student.Gender.MALE, addr2, csDept);
        Student s3 = new Student("ava harrington", Student.Gender.FEMALE, addr3, csDept);

        prog1.registerStudent(s1);
        prog1.registerStudent(s2);
        prog1.registerStudent(s3);

        prog1.generateScores();
        prog1.displayScores();
    }
}
