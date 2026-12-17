package org.example;

import org.junit.Assert;
import org.junit.Test;

public class DepartmentTest {

    @Test
    public void testIsDepartmentNameValidTrue() {
        Assert.assertTrue(Department.isDepartmentNameValid("Computer Science"));
        Assert.assertTrue(Department.isDepartmentNameValid("Math"));
    }

    @Test
    public void testIsDepartmentNameValidFalse() {
        Assert.assertFalse(Department.isDepartmentNameValid("Computer Science 101"));
        Assert.assertFalse(Department.isDepartmentNameValid("CS@Department"));
        Assert.assertFalse(Department.isDepartmentNameValid(""));
        Assert.assertFalse(Department.isDepartmentNameValid(null));
    }

    @Test
    public void testConstructorValidName() {
        Department dept = new Department("computer science");
        Assert.assertNotNull(dept.getDepartmentId());
        Assert.assertTrue(dept.getDepartmentId().startsWith("D"));
        Assert.assertEquals("Computer Science", dept.getDepartmentName());
    }

    @Test
    public void testConstructorInvalidName() {
        Department dept = new Department("Math123");
        Assert.assertNull(dept.getDepartmentId());
        Assert.assertNull(dept.getDepartmentName());
    }

    @Test
    public void testSetDepartmentName() {
        Department dept = new Department("Math");
        dept.setDepartmentName("Invalid123");
        Assert.assertEquals("Math", dept.getDepartmentName());

        dept.setDepartmentName("pure and applied science");
        Assert.assertEquals("Pure And Applied Science", dept.getDepartmentName());
    }
}
