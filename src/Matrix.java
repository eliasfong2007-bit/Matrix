import components.simplewriter.SimpleWriter;

/**
 * Matrix Interface with enhanced secondary methods.
 */
public interface Matrix extends MatrixKernel {

    /**
     * Returns a string representation of this.
     *
     * @see java.lang.Object#toString()
     * @return String representation of this.
     */
    @Override
    String toString();

    /**
     * Evaluate whether two matrices are equivalent.
     *
     * @param o
     *            object this is compared to.
     *
     * @return Whether or not two matrices are equal.
     */
    @Override
    boolean equals(Object o);

    /**
     * Pretty prints this.
     *
     * @param out
     */
    void prettyPrint(SimpleWriter out);

    // TODO - add hashcode to this interface.

    /**
     * Returns a 1 x this.numberOfColumns matrix representing the row at
     * specified index i.
     *
     * @param i
     * @return Matrix as described above.
     */
    Matrix row(int i);

    /**
     * Creates a new row of 0.0's for this after its final row.
     */
    void appendRow();

    /**
     * Creates a new row of 0.0's for this after its final row.
     */
    void appendColumn();

    /**
     * Removes the final column of this and returns it as a 1 x
     * this.numberOfRows Matrix.
     *
     * @return Matrix as described above.
     */
    Matrix removeLastColumn();

    /**
     * Removes the final column of this and returns it as a 1 x
     * this.numberOfRows Matrix.
     *
     * @return Matrix as described above.
     */
    Matrix removeLastRow();

    /**
     * Swaps two rows in this.
     *
     * @param row1
     *            Index for first row.
     * @param row2
     *            Index for second row.
     */
    void swapRows(int row1, int row2);

    /**
     *
     * Adds one row (rowToAdd) to another (rowToAddTo).
     *
     * @param rowToAddTo
     *            Index for row that is being added to.
     *
     * @param rowToAdd
     *            Index for row that is being added to.
     * @requires This is not an empty matrix.
     */
    void addRows(int rowToAddTo, int rowToAdd);

    /**
     *
     * Subtracts one row (rowToSubtract) from another (rowToSubtractFrom).
     *
     * @param rowToSubtractFrom
     *            Index for row being subtracted from.
     *
     * @param rowToSubtract
     *            Index for row that will be subtracted.
     * @requires This is not empty.
     */
    void subtractRows(int rowToSubtractFrom, int rowToSubtract);

    /**
     *
     * Multiplies a row at index i by some double, factor.
     *
     * @param i
     *
     * @param factor
     * @requires This is not empty.
     */
    void multiplyRow(int i, double factor);

    /**
     *
     * Adds a matrix, m, to this.
     *
     * @param m
     *            Matrix being added to this.
     * @requires this and m have the same dimensions.
     */
    void add(Matrix m);

    /**
     * Multiplies this my another matrix m.
     *
     * @param m
     *            Matrix to be multiplied.
     * @return The product of multiplying this by m.
     * @requires this.numberOfRows == this.numberOfColumns
     */
    Matrix multiply(Matrix m);

}
