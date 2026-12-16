package org.example;

import org.junit.Assert;
import org.junit.Test;

public class AddressTest {

    @Test
    public void testIsPostalCodeValidTrue() {
        Assert.assertTrue(Address.isPostalCodeValid("H3Z2Y7"));
        Assert.assertTrue(Address.isPostalCodeValid("a1b2c3"));
    }

    @Test
    public void testIsPostalCodeValidFalse() {
        Assert.assertFalse(Address.isPostalCodeValid("123456"));
        Assert.assertFalse(Address.isPostalCodeValid("ABCDEF"));
        Assert.assertFalse(Address.isPostalCodeValid("H3Z2Y"));
        Assert.assertFalse(Address.isPostalCodeValid("H3Z2Y78"));
        Assert.assertFalse(Address.isPostalCodeValid(null));
    }

    @Test
    public void testConstructorValidPostalCode() {
        Address address = new Address(123, "Main St", "Montreal", Address.Province.QC, "h3z2y7");
        Assert.assertEquals(123, address.getStreetNo());
        Assert.assertEquals("Main St", address.getStreet());
        Assert.assertEquals("Montreal", address.getCity());
        Assert.assertEquals(Address.Province.QC, address.getProvince());
        Assert.assertEquals("H3Z2Y7", address.getPostalCode());
    }

    @Test
    public void testConstructorInvalidPostalCode() {
        Address address = new Address(123, "Main St", "Montreal", Address.Province.QC, "INVALID");
        Assert.assertEquals(0, address.getStreetNo());
        Assert.assertNull(address.getStreet());
        Assert.assertNull(address.getCity());
        Assert.assertNull(address.getProvince());
        Assert.assertNull(address.getPostalCode());
    }

    @Test
    public void testSetPostalCode() {
        Address address = new Address(123, "Main St", "Montreal", Address.Province.QC, "H3Z2Y7");
        address.setPostalCode("INVALID");
        Assert.assertEquals("H3Z2Y7", address.getPostalCode());

        address.setPostalCode("g1r4p5");
        Assert.assertEquals("G1R4P5", address.getPostalCode());
    }
}
