package studentgrade;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

/*
 * ==========================================================
 *   Migration Note: JUnit 3.8.1  →  JUnit 5 (Jupiter)
 * ==========================================================
 *
 * Type of Maintenance: 
 * ---------------------
 * Perfective Maintenance 
 * → We are updating the testing framework to a newer version 
 *   (JUnit 5) without changing program functionality.
 *
 * ==========================================================
 * Key Differences Between JUnit 3.8.1 and JUnit 5
 * ==========================================================
 * | Feature              | JUnit 3.8.1                        | JUnit 5 (Jupiter)                        |
 * |----------------------|------------------------------------|-------------------------------------------|
 * | **Inheritance**      | Must extend TestCase               | No inheritance required                   |
 * | **Test Detection**   | Method names must start with 'test'| Annotate methods with @Test               |
 * | **Annotations**      | Not supported                      | Fully annotation-based                    |
 * | **Assertions**       | assertEquals from TestCase         | assertEquals from Assertions class        |
 * | **Setup/Teardown**   | setUp(), tearDown() methods        | @BeforeEach, @AfterEach annotations       |
 * | **Packages**         | junit.framework.*                  | org.junit.jupiter.api.*                   |
 * | **Constructor**      | Requires constructor with test name| No constructor needed                     |
 * | **Execution Engine** | JUnit 3 runner                     | JUnit Platform + Jupiter Engine           |
 *
 * ==========================================================
 * How to Upgrade:
 * ==========================================================
 * 1. Remove `extends TestCase`
 * 2. Remove constructor with String parameter
 * 3. Annotate test methods with `@Test`
 * 4. Import static assertion methods:
 *    import static org.junit.jupiter.api.Assertions.*;
 * 5. Delete old JUnit 3 dependency and add:
 *
 *    <dependency>
 *        <groupId>org.junit.jupiter</groupId>
 *        <artifactId>junit-jupiter</artifactId>
 *        <version>5.10.0</version>
 *        <scope>test</scope>
 *    </dependency>
 *
 * ==========================================================
 * Git Instructions:
 * ==========================================================
 * Create new branch for migration:
 *    git checkout -b junit5-refactor
 * Commit changes:
 *    git add src/studentgrade/StudentGradeTest.java
 *    git commit -m "Refactor StudentGradeTest from JUnit 3.8.1 to JUnit 5"
 *
 * ==========================================================
 * Result:
 * ==========================================================
 * Tests are cleaner, modern, and compatible with latest IDEs
 * and build tools. The logic of StudentGrade remains unchanged.
 *
 */

/* JUnit 5 version */
public class StudentGradeTest {

    @Test
    void testGetGrade95() {
        System.out.println("getGrade 95");
        int mark = 95;
        String expected = "A";
        String result = StudentGrade.getGrade(mark);
        assertEquals(expected, result);
    }

    @Test
    void testGetGrade85() {
        System.out.println("getGrade 85");
        int mark = 85;
        String expected = "B";
        String result = StudentGrade.getGrade(mark);
        assertEquals(expected, result);
    }

    @Test
    void testGetGrade75() {
        System.out.println("getGrade 75");
        int mark = 75;
        String expected = "F";
        String result = StudentGrade.getGrade(mark);
        assertEquals(expected, result);
    }
}
