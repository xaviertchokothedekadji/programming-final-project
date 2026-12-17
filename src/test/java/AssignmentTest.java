package org.example;

import org.junit.Assert;
import org.junit.Test;

import java.util.Arrays;

public class AssignmentTest {

    @Test
    public void testCalcAssignmentAvgNormal() {
        Assignment assignment = new Assignment("Assignment 1", 20.0);
        assignment.getScores().addAll(Arrays.asList(80, 90, 100));

        Assert.assertEquals(90.0, assignment.calcAssignmentAvg(), 0.001);
    }

    @Test
    public void testCalcAssignmentAvgWithNull() {
        Assignment assignment = new Assignment("Assignment 2", 30.0);
        assignment.getScores().addAll(Arrays.asList(80, null, 100));

        Assert.assertEquals(90.0, assignment.calcAssignmentAvg(), 0.001);
    }

    @Test
    public void testCalcAssignmentAvgEmpty() {
        Assignment assignment = new Assignment("Exam 1", 50.0);

        Assert.assertEquals(0.0, assignment.calcAssignmentAvg(), 0.001);
    }
}
