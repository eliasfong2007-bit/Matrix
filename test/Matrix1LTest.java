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
     * Main method to be used for some troubleshooting.
     *
     * @param ags
     */
    public static void main(String[] ags) {
        SimpleWriter out = new SimpleWriter1L();
        Matrix testMatrix = constructorFromArgs("1", "2", "3", "NEW_ROW", "4",
                "5", "6", "NEW_ROW", "7", "8", "9");
        out.print(testMatrix.toString());
        out.close();
    }

}
