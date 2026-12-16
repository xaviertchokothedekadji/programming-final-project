import org.junit.Assert;
import org.junit.Test;
import util.Util;

public class UtilTest {

    @Test
    public void testToTitleCaseLowerCase() {
        String input = "computer science and math";
        String expected = "Computer Science And Math";
        Assert.assertEquals(expected, Util.toTitleCase(input));
    }

    @Test
    public void testToTitleCaseMixedCase() {
        String input = "yI wAnG";
        String expected = "Yi Wang";
        Assert.assertEquals(expected, Util.toTitleCase(input));
    }

    @Test
    public void testToTitleCaseSingleWord() {
        String input = "programming";
        String expected = "Programming";
        Assert.assertEquals(expected, Util.toTitleCase(input));
    }

    @Test
    public void testToTitleCaseEmptyString() {
        String input = "";
        String expected = "";
        Assert.assertEquals(expected, Util.toTitleCase(input));
    }
}