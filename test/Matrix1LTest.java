import static org.junit.Assert.assertEquals;

import org.junit.Test;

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

    // TODO - Test methods inherrited from standard.

    /**
     * Tests if newInstance returns a Matrix1L when called on Matrix1L.
     */
    @Test
    public void newInstanceTest() {
        Matrix ref = new Matrix1L();
        Matrix test = ref.newInstance();
        assertEquals(ref, test);
    }

    /**
     * Tests the clear method on Matrix1L.
     */
    @Test
    public void clearTest() {
        Matrix test = constructorFromArgs("1", "2", "3", "NEW_ROW", "4", "5",
                "6", "NEW_ROW", "7", "8", "9");
        Matrix ref = new Matrix1L();
        test.clear();
        assertEquals(ref, test);
    }

    /**
     * Tests transferFrom method on Matrix1L.
     */
    @Test
    public void transferFromTest() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix toTransferTo = new Matrix1L();
        Matrix refMatrixPostTransfer = constructorFromArgs("1", "2", "3",
                "NEW_ROW", "4", "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrixEmpty = new Matrix1L();
        toTransferTo.transferFrom(testMatrix);
        assertEquals(refMatrixEmpty, testMatrix);
        assertEquals(refMatrixPostTransfer, toTransferTo);
    }

    /**
     * Test numberOfRows() when this is empty.
     */
    @Test
    public void numberOfRowsEmpty() {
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
    public void numberOfRowsOneByOne() {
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
    public void numberOfRowsRoutine() {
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
    public void numberOfColumnsEmpty() {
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
    public void numberOfColumnsOneByOne() {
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
    public void numberOfColumnsTypical() {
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
    public void columnOneByOneMatrix() {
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
    public void columnTypical1() {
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
    public void columnTypical2() {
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
    public void columnTypical3() {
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
     * Test createRow on an empty Matrix.
     */
    @Test
    public void createRowEmptyMatrix() {
        Matrix testMatrix = new Matrix1L();
        Matrix refMatrix = constructorFromArgs("0");
        testMatrix.createRow(1);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Test createRow() in the when it had to insert a row in the middle of a
     * matrix.
     */
    @Test
    public void createRowMiddleOfMatrix() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "0",
                "0", "0", "NEW_ROW", "4", "5", "6", "NEW_ROW", "7", "8", "9");
        testMatrix.createRow(2);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Test createRow() when it appends to the end of a matrix.
     */
    @Test
    public void createRowAppend() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9", "NEW_ROW", "0", "0", "0");
        testMatrix.createRow(4);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * test removeRow on the smallest possible input.
     */
    @Test
    public void removeRowOneByOne() {
        Matrix testMatrix = newEmptyMatrix(1, 1);
        Matrix refMatrix = new Matrix1L();
        Matrix testReturn = testMatrix.removeRow(1);
        Matrix refReturn = constructorFromArgs("0");
        assertEquals(refMatrix, testMatrix);
        assertEquals(refReturn, testReturn);
    }

    /**
     * Tests removeRow when it removes the middle row.
     */
    @Test
    public void removeRowMiddle() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "7",
                "8", "9");
        Matrix testReturn = testMatrix.removeRow(2);
        Matrix refReturn = constructorFromArgs("4", "5", "6");
        assertEquals(refMatrix, testMatrix);
        assertEquals(refReturn, testReturn);
    }

    /**
     * Test remove row when it has to remove the last row.
     */
    @Test
    public void removeRowLastRow() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6");
        Matrix testReturn = testMatrix.removeRow(3);
        Matrix refReturn = constructorFromArgs("7", "8", "9");
        assertEquals(refMatrix, testMatrix);
        assertEquals(refReturn, testReturn);
    }

    /**
     * Test createColumn on an empty Matrix.
     */
    @Test
    public void createColumnEmpty() {
        Matrix testMatrix = new Matrix1L();
        Matrix refMatrix = constructorFromArgs("0");
        testMatrix.createColumn(1);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Test create column when it inserts into the middle of a matrix.
     */
    @Test
    public void createColumnMiddle() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "0", "2", "3", "NEW_ROW",
                "4", "0", "5", "6", "NEW_ROW", "7", "0", "8", "9");
        testMatrix.createColumn(2);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Tests createColumn when it appends to a matrix.
     */
    @Test
    public void createColumnAppend() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "0", "NEW_ROW",
                "4", "5", "6", "0", "NEW_ROW", "7", "8", "9", "0");
        testMatrix.createColumn(4);
        assertEquals(refMatrix, testMatrix);
    }

    /**
     * Tests removeColumn with the smallest possible column input.
     */
    @Test
    public void removeColumnOneByOne() {
        Matrix testMatrix = newEmptyMatrix(1, 1);
        Matrix refMatrix = new Matrix1L();
        Matrix testReturn = testMatrix.removeColumn(1);
        Matrix refReturn = newEmptyMatrix(1, 1);
        assertEquals(refMatrix, testMatrix);
        assertEquals(refReturn, testReturn);
    }

    /**
     * Tests removeColumn() when it removes the middle column of a matrix.
     */
    @Test
    public void removeColumnMiddle() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "3", "NEW_ROW", "4", "6",
                "NEW_ROW", "7", "9");
        Matrix testReturn = testMatrix.removeColumn(2);
        Matrix refReturn = newEmptyMatrix(3, 1);
        refReturn.setEntry(1, 1, 2);
        refReturn.setEntry(2, 1, 5);
        refReturn.setEntry(3, 1, 8);
        assertEquals(refMatrix, testMatrix);
        assertEquals(refReturn, testReturn);
    }

    /**
     * Test removeColumn() when it removes the last column of a matrix.
     */
    @Test
    public void removeColumnLastColumn() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "NEW_ROW", "4", "5",
                "NEW_ROW", "7", "8");
        Matrix testReturn = testMatrix.removeColumn(3);
        Matrix refReturn = newEmptyMatrix(3, 1);
        refReturn.setEntry(1, 1, 3);
        refReturn.setEntry(2, 1, 6);
        refReturn.setEntry(3, 1, 9);
        assertEquals(refMatrix, testMatrix);
        assertEquals(refReturn, testReturn);
    }

    /**
     * Test for entry.
     */
    @Test
    public void entryTest() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Double testReturn = testMatrix.entry(2, 2);
        Double refReturn = 5.0;
        assertEquals(refMatrix, testMatrix);
        assertEquals(refReturn, testReturn);
    }

    /**
     * Tests setEntry.
     */
    @Test
    public void setEntryTest() {
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        Matrix refMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "100", "6", "NEW_ROW", "7", "8", "9");
        Double newValue = 100.0;
        testMatrix.setEntry(2, 2, newValue);
        assertEquals(refMatrix, testMatrix);
    }

}
