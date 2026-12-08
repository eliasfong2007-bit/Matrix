import static org.junit.Assert.assertEquals;

import org.junit.Test;

/**
 * JUnit test fixture for MatrixSecondary MatrixSecondaryTest.
 */
public class MatrixSecondaryTest {

    /**
     * Helper constructor method for testing suite.
     *
     * @param args
     *            String arguments to construct the matrix
     * @return A new Matrix1L of doubled constructed from strings such that each
     *         entry is inserting left-right, then top to bottom. NEW_ROW String
     *         means that a new row is created.
     * @requires Inputs are arranged such that each row has the same amount of
     *           entries
     * @ensures A matrix is constructed based on intuitive order of the args.
     */
    private static Matrix constructorFromArgs(String... args) {
        int counter = 0;
        Matrix result = new Matrix1L();
        // Construct our first row.
        while (counter < args.length && !args[counter].equals("NEW_ROW")) {
            result.createColumn(counter + 1);
            result.setEntry(1, counter + 1, Double.parseDouble(args[counter]));
            counter++;
        }
        int columnCounter = 1;
        while (counter < args.length) {
            if (args[counter].equals("NEW_ROW")) {
                result.createRow(result.numberOfRows() + 1);
                columnCounter = 1;
            } else {
                result.setEntry(result.numberOfRows(), columnCounter,
                        Double.parseDouble(args[counter]));
                columnCounter++;
            }
            counter++;
        }
        return result;
    }

    /**
     * Helper method for test suite. Creates an empty matrix of specific
     * dimension.
     *
     * @param i
     * @param j
     * @return An empty matrix of i by j dimensions
     * @requires both i and j are integers
     * @ensures matrix described above is returned
     */
    private static Matrix newEmptyMatrix(int i, int j) {
        Matrix result = new Matrix1L();
        while (result.numberOfRows() < i) {
            result.appendRow();
        }
        while (result.numberOfColumns() < j) {
            result.appendColumn();
        }
        return result;
    }

    /**
     * Test equals with an object of different type.
     */
    @SuppressWarnings("unlikely-arg-type")
    @Test
    public void equalsTestDifferentObjectType() {
        boolean objectOfDifferentType = true;
        Matrix testMatrix = newEmptyMatrix(3, 3);
        boolean expectedResult = false;
        boolean result = testMatrix.equals(objectOfDifferentType);
        assertEquals(expectedResult, result);
    }

    /**
     * Test equals with matrices of different sizes.
     */
    @Test
    public void equalsTestDifferentSizes() {
        Matrix testMatrix = newEmptyMatrix(3, 3);
        Matrix refMatrix = newEmptyMatrix(2, 2);
        boolean expectedResult = false;
        boolean result = testMatrix.equals(refMatrix);
        assertEquals(expectedResult, result);
    }

    /**
     * Test equals with two aliased objects.
     */
    @Test
    public void equalsWithAlias() {
        Matrix testMatrix = newEmptyMatrix(3, 3);
        Matrix refMatrix = testMatrix;
        boolean expectedResult = true;
        boolean result = testMatrix.equals(refMatrix);
        assertEquals(expectedResult, result);
    }

    /**
     * Test equals with object of assigned value null.
     */
    @Test
    public void equalsWithNull() {
        Matrix testMatrix = newEmptyMatrix(3, 3);
        boolean expectedResult = false;
        boolean result = testMatrix.equals(null);
        assertEquals(expectedResult, result);
    }

    /**
     * Test equals in an ordinary case where it should result in true.
     */
    @Test
    public void equalsOrdinaryTrue() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        boolean expectedResult = true;
        boolean result = testMatrix.equals(refMatrix);
        assertEquals(expectedResult, result);
    }

    /**
     * Test equals in an ordinary case where it should result in true.
     */
    @Test
    public void equalsOrdinaryFalse() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "17", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        boolean expectedResult = false;
        boolean result = testMatrix.equals(refMatrix);
        assertEquals(expectedResult, result);
    }

    /**
     * Tests toString on an empty matrix.
     */
    @Test
    public void toStringEmpty() {
        Matrix testMatrix = new Matrix1L();
        String expectedResult = "";
        String result = testMatrix.toString();
        assertEquals(expectedResult, result);
    }

    /**
     * Tests toString on a 1x1 matrix.
     */
    @Test
    public void toStringOneByOne() {
        Matrix testMatrix = constructorFromArgs("1");
        String expectedResult = "1.0, /";
        String result = testMatrix.toString();
        assertEquals(expectedResult, result);
    }

    /**
     * Tests to string on an ordinary base case.
     */
    @Test
    public void toStringTypical() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        String expectedResult = "1.0, 2.0, 3.0, /4.0, 5.0, 6.0, /7.0, 8.0, 9.0";
        String result = testMatrix.toString();
        assertEquals(expectedResult, result);
    }

    /**
     * Tests that hashCode returns the same positive integer if it is called on
     * the same object multiple times.
     */
    @Test
    public void hashCodeMultipleCallConsistencyTest() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        int hashCode1 = testMatrix.hashCode();
        int hashCode2 = testMatrix.hashCode();
        assertEquals(hashCode1, hashCode2);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Tests that hashCode outputs the same output if two matrices are equal.
     */
    @Test
    public void hashCodeEqualityConsistencyTest() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        int testHashCode = testMatrix.hashCode();
        int refHashCode = refMatrix.hashCode();
        assertEquals(refHashCode, testHashCode);
        assertEquals(refMatrix, testMatrix);
    }

    /*
     * PRETTYPRINT is NOT being tested: it is just an application of too String.
     */

    /**
     * tests row on a 1x1 matrix (smallest input).
     */
    @Test
    public void rowOneByOneTest() {
        Matrix testMatrix = newEmptyMatrix(1, 1);
        Matrix refMatrix = newEmptyMatrix(1, 1);
        Matrix testRow = testMatrix.row(1);
        Matrix refRow = newEmptyMatrix(1, 1);
        assertEquals(refMatrix, testMatrix);
        assertEquals(refRow, testRow);
    }

    /**
     * Tests row method on a typical matrix.
     */
    @Test
    public void rowTypicalMatrixTest() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix testRow = testMatrix.row(2);
        Matrix refRow = newEmptyMatrix(1, 3);
        refRow.setEntry(1, 1, 4);
        refRow.setEntry(1, 2, 5);
        refRow.setEntry(1, 3, 6);
        assertEquals(refMatrix, testMatrix);
        assertEquals(refRow, testRow);
    }

    /**
     * Tests if appendRow() works on an empty matrix.
     */
    @Test
    public void appendRowEmpty() {
        Matrix testMatrix = new Matrix1L();
        Matrix refMatrix = newEmptyMatrix(1, 1);
        testMatrix.appendRow();
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Tests if appendRow() works on a 1x1 matrix.
     */
    @Test
    public void appendRowOneByOne() {
        Matrix testMatrix = newEmptyMatrix(1, 1);
        Matrix refMatrix = newEmptyMatrix(2, 1);
        testMatrix.appendRow();
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Tests appendRow() in a typical use case.
     */
    @Test
    public void appendRowTypical() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9", "NEW_ROW", "0", "0", "0");
        testMatrix.appendRow();
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Tests appendColumn when this is empty.
     */
    @Test
    public void appendColumnEmpty() {
        Matrix testMatrix = new Matrix1L();
        Matrix refMatrix = newEmptyMatrix(1, 1);
        testMatrix.appendColumn();
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Tests appendColumn() on a 1x1 matrix.
     */
    @Test
    public void appendColumnOneByOne() {
        Matrix testMatrix = newEmptyMatrix(1, 1);
        Matrix refMatrix = newEmptyMatrix(1, 2);
        testMatrix.appendColumn();
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Tests appendColumn() on a typical use case.
     */
    @Test
    public void appendColumnTypical() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "0", "NEW_ROW",
                "4", "5", "6", "0", "NEW_ROW", "7", "8", "9", "0");
        testMatrix.appendColumn();
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Tests removeLastRow on a 1x1 matrix.
     */
    @Test
    public void removeLastRowOneByOne() {
        Matrix testMatrix = newEmptyMatrix(1, 1);
        Matrix refMatrix = new Matrix1L();
        Matrix testReturn = testMatrix.removeLastRow();
        Matrix refReturn = newEmptyMatrix(1, 1);
        assertEquals(refReturn, testReturn);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Tests removeLastRow() with a typical 3x3 matrix.
     */
    @Test
    public void removeLastRowTypical() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6");
        Matrix testReturn = testMatrix.removeLastRow();
        Matrix refReturn = constructorFromArgs("7", "8", "9");
        assertEquals(refReturn, testReturn);
        assertEquals(refMatrix, testMatrix);
    }

    // TODO - implement rest of tests, starting with removeLastColumn.

}
