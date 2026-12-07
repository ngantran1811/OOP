package Task2;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class StringManipulatorTest {

    private StringManipulator manipulator;

    @BeforeEach
    void setUp() {
        manipulator = new StringManipulator();
    }

    // for testing
    @Test
    void testConcatenate() {
        assertEquals("HelloWorld", manipulator.concatenate("Hello", "World"));
        assertEquals("Java here", manipulator.concatenate("Java ", "here"));
        assertEquals("Test", manipulator.concatenate("Test", ""));
    }

    @Test
    void testFindLength() {
        assertEquals(5, manipulator.findLength("Hello"));
        assertEquals(0, manipulator.findLength(""));
        assertEquals(11, manipulator.findLength("Hello World"));
    }

    @Test
    void testConvertToUpperCase() {
        assertEquals("HELLO", manipulator.convertToUpperCase("hello"));
        assertEquals("JAVA PROGRAMMING", manipulator.convertToUpperCase("Java Programming"));
        assertEquals("", manipulator.convertToUpperCase(""));
    }

    @Test
    void testConvertToLowerCase() {
        assertEquals("hello", manipulator.convertToLowerCase("HELLO"));
        assertEquals("christmas day", manipulator.convertToLowerCase("Christmas Day"));
        assertEquals("", manipulator.convertToLowerCase(""));
    }

    @Test
    void testContainsSubstring() {
        assertTrue(manipulator.containsSubstring("Hello World", "World"));
        assertTrue(manipulator.containsSubstring("Moi", ""));
        assertFalse(manipulator.containsSubstring("Hello World", "Java"));
        assertFalse(manipulator.containsSubstring("Hello", "hello")); // Case-sensitive check
    }
}