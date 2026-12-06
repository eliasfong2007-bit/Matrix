import static org.junit.Assert.assertEquals;

import org.junit.Test;

import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * JUnit Test fixture for Matrix1L.
 *
 * @author Elias Fong
 */
public class Matrix1LTest {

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
        while (!args[counter].equals("NEW_ROW")) {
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

    // TODO - Test methods inherrited from standard.

    /**
     * Test numberOfRows() when this is empty.
     */
    @Test
    public static void numberOfRowsEmpty() {
        Matrix testMatrix = new Matrix1L();
        Matrix refMatrix = new Matrix1L();
        int numberOfRows = testMatrix.numberOfRows();
        assertEquals(0, numberOfRows);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Test numberOfRows() when this is a 1x1 matrix.
     */
    @Test
    public static void numberOfRowsOneByOne() {
        Matrix testMatrix = newEmptyMatrix(1, 1);
        Matrix refMatrix = newEmptyMatrix(1, 1);
        int numbersOfRows = testMatrix.numberOfRows();
        assertEquals(1, numbersOfRows);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Test a routine 3x3 matrix as an example of this.
     */
    @Test
    public static void numberOfRowsRoutine() {
        Matrix testMatrix = newEmptyMatrix(3, 3);
        Matrix refMatrix = newEmptyMatrix(3, 3);
        int numberOfRows = testMatrix.numberOfRows();
        assertEquals(3, numberOfRows);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Tests numberOfColumns() on an empty matrix.
     */
    @Test
    public static void numberOfColumnsEmpty() {
        Matrix testMatrix = newEmptyMatrix(0, 0);
        Matrix refMatrix = newEmptyMatrix(0, 0);
        int numberOfColumns = testMatrix.numberOfColumns();
        assertEquals(0, numberOfColumns);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Tests numberOfColumns() on a 1x1 matrix.
     */
    @Test
    public static void numberOfColumnsOneByOne() {
        Matrix testMatrix = newEmptyMatrix(1, 1);
        Matrix refMatrix = newEmptyMatrix(1, 1);
        int numberOfColumns = testMatrix.numberOfColumns();
        assertEquals(1, numberOfColumns);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Test numberOfColumns() on a typical 3x3 matrix.
     */
    @Test
    public static void numberOfColumnsTypical() {
        Matrix testMatrix = newEmptyMatrix(3, 3);
        Matrix refMatrix = newEmptyMatrix(3, 3);
        int numberOfColumns = testMatrix.numberOfColumns();
        assertEquals(3, numberOfColumns);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Tests column method on smallest possible input.
     */
    @Test
    public static void columnOneByOneMatrix() {
        Matrix testMatrix = constructorFromArgs("1");
        Matrix refMatrix = constructorFromArgs("1");
        Matrix testReturn = testMatrix.column(1);
        // refMatrix should be equal to both the returned matrix and testMatrix
        assertEquals(refMatrix, testReturn);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * First test of column on a typical 3x3 matrix.
     */
    @Test
    static void columnTypical1() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refReturn = newEmptyMatrix(refMatrix.numberOfRows(),
                refMatrix.numberOfColumns());
        refReturn.setEntry(1, 1, 1.0);
        refReturn.setEntry(1, 2, 4.0);
        refReturn.setEntry(1, 3, 7.0);
        Matrix testReturn = testMatrix.column(1);
        assertEquals(refReturn, testReturn);
        assertEquals(refMatrix, testMatrix);

    }

    /**
     * Second test of column on a typical 3x3 matrix.
     */
    @Test
    static void columnTypical2() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refReturn = newEmptyMatrix(refMatrix.numberOfRows(),
                refMatrix.numberOfColumns());
        refReturn.setEntry(1, 1, 2.0);
        refReturn.setEntry(1, 2, 5.0);
        refReturn.setEntry(1, 3, 8.0);
        Matrix testReturn = testMatrix.column(2);
        assertEquals(refReturn, testReturn);
        assertEquals(refMatrix, testMatrix);

    }

    /**
     * Third test of column on a typical 3x3 matrix.
     */
    @Test
    static void columnTypical3() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refReturn = newEmptyMatrix(refMatrix.numberOfRows(),
                refMatrix.numberOfColumns());
        refReturn.setEntry(1, 1, 3.0);
        refReturn.setEntry(1, 2, 6.0);
        refReturn.setEntry(1, 3, 9.0);
        Matrix testReturn = testMatrix.column(3);
        assertEquals(refReturn, testReturn);
        assertEquals(refMatrix, testMatrix);

    }

    /**
     * Main method to be used for some troubleshooting.
     *
     * @param ags
     */
    public static void main(String[] ags) {
        SimpleWriter out = new SimpleWriter1L();
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix testTwo = newEmptyMatrix(3, 3);
        out.println(testMatrix.toString());
        testTwo.prettyPrint(out);
        out.close();
    }

}
