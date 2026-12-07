import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Solver for systems of linear equations that uses the Matrix component.
 * LinearEquationSolver
 */
public final class LinearEquationSolver {

    /**
     * Constant used to deal with slight inaccuracy when dealing with floating
     * points.
     */
    private static final double EPSILON = 1e-17;

    /**
     * Private constructor to prevent instantiation, and make my IDE shut up.
     */
    private LinearEquationSolver() {
    }

    /**
     * Helper Method for the main method. Prompts user to set values for the
     * system of equations.
     *
     * @param in
     *            SimpleReader for user input
     * @param out
     *            SimpleWriter for use input
     * @param system
     *            Matrix representation of system of equations
     * @requires in and out are open, system is not null or empty. User inputs
     *           can be parsed into doubles
     * @ensures user input is inserted into the matrix representing the system.
     */
    private static void setInitialSystem(SimpleReader in, SimpleWriter out,
            Matrix system) {
        for (int i = 1; i <= system.numberOfRows(); i++) {
            for (int j = 1; j <= system.numberOfColumns(); j++) {
                if (j == system.numberOfColumns()) {
                    out.print("Value of right-hand constant for equation " + i
                            + ": ");
                    Double entry = in.nextDouble();
                    system.setEntry(i, j, entry);
                    out.println();
                } else {
                    out.print("Value of coefficient of X_" + j
                            + " for equation " + i + ": ");
                    Double entry = in.nextDouble();
                    system.setEntry(i, j, entry);
                    out.println();
                }

            }

        }
    }

    /**
     * Helper method for LinearEquationSolver. Performs algorithm to convert
     * system to reduced row echelon form, provided it is possible to do so.
     *
     * @param system
     *            Matrix to be manipulated
     * @requires system is not null; system is not empty.
     * @ensures if possible, the matrix is converted to reduced row echelon
     *          form.
     */
    private static void rref(Matrix system, int numOfVariables) {
        // TODO - implement this method.
    }

    /**
     * Main method for the application of matrix component.
     *
     * @param args
     */
    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();
        Matrix system = new Matrix1L();
        out.print("How many variables are in this system: ");
        int numOfVariables = in.nextInteger();
        out.println();
        while (system.numberOfRows() < numOfVariables) {
            system.appendRow();
        }
        while (system.numberOfColumns() < numOfVariables) {
            system.appendColumn();
        }
        system.appendColumn(); // append a final column where the constants would go.
        setInitialSystem(in, out, system); // Initialize system of equations.
        rref(system numOfVariables);
        system.prettyPrint(out);
        in.close();
        out.close();
    }

}
