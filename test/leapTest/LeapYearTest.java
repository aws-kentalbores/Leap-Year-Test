package leapTest;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.AfterAll;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.MethodOrderer;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;

import main.LeapYear;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
class LeapYearTest {
    
    LeapYear leapYear;

    @BeforeAll
    static void setUpBeforeClass() throws Exception {
        System.out.println("Starting LeapYear Tests...");
    }

    @AfterAll
    static void tearDownAfterClass() throws Exception {
        System.out.println("Finished LeapYear Tests.");
    }

    @BeforeEach
    void setUp() throws Exception {
    }

    @AfterEach
    void tearDown() throws Exception {
    }

    //testIntegerDivision_WhenFourIsDividedByTwo_ShouldReturnTwo
    
    /**
        test cases:
        • Test case #1: Divisible by 400.
        • Test case #2: Divisible by 100 but not 400.
        • Test case #3: Divisible by 4 but not 100.
        • Test case #4: Divisible by 4.
        • Test case #5: Random leap year.
        • Test case #6: Random non-leap year.
        leapyear = (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0));
    **/
    
    @Order(1)
    @Test
    @DisplayName("Test case #1: Divisible by 400")
    void testLeapYear_WhenDivisibleBy400_ShouldReturnTrue() {
        leapYear = new LeapYear(2000);
        assertTrue(leapYear.isLeapYear());
    }
    
    @Order(2)
    @Test
    @DisplayName("Test case #2: Divisible by 100 but not 400")
    void testLeapYear_WhenDivisibleBy100ButNot400_ShouldReturnFalse() {
        leapYear = new LeapYear(1900);
        assertFalse(leapYear.isLeapYear());
    }

    @Order(3)
    @Test
    @DisplayName("Test case #3: Divisible by 4 but not 100")
    void testLeapYear_WhenDivisibleBy4ButNot100_ShouldReturnTrue() {
        leapYear = new LeapYear(2024);
        assertTrue(leapYear.isLeapYear());
    }

    @Test
    @Order(4)
    @DisplayName("Test case #4: Not divisible by 4")
    void testLeapYear_WhenNotDivisibleBy4_ShouldReturnFalse() {
        leapYear = new LeapYear(2023);
        assertFalse(leapYear.isLeapYear());
    }

    @Test
    @Order(5)
    @DisplayName("Test case #5: Random leap year")
    void testLeapYear_WhenRandomLeapYear_ShouldReturnTrue() {
        leapYear = new LeapYear(1600);
        assertTrue(leapYear.isLeapYear());
    }

    @Test
    @Order(6)
    @DisplayName("Test case #6: Random non-leap year")
    void testLeapYear_WhenRandomNonLeapYear_ShouldReturnFalse() {
        leapYear = new LeapYear(2018);
        assertFalse(leapYear.isLeapYear());
    }
    
    @Test
    @Order(7)
    @DisplayName("Test main method execution")
    void testMain() {
        LeapYear.main(new String[]{});
    }

}
