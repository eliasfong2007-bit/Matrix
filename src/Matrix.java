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
     * @requires this is of class Matrix.
     * @ensures a string representation of this is output.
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
     * @requires o is an object
     * @ensures whether this contents of o are equivalent to this.
     */
    @Override
    boolean equals(Object o);

    /**
     * Pretty prints this.
     *
     * @param out
     * @requires this is of class Matrix and not null
     * @ensures this is pretty-printed to specified SimpleWriter
     */
    void prettyPrint(SimpleWriter out);

    /**
     * Generates a hashCode for a matrix.
     *
     * @return An integer for hashing. Algorithm tries to ensure they are
     *         spread.
     * @requires this is not null
     * @ensures a hashCode is output for this.
     */
    @Override
    int hashCode();

    /**
     * Returns a 1 x this.numberOfColumns matrix representing the row at
     * specified index i.
     *
     * @param i
     * @return Matrix as described above.
     * @requires i is a valid row index of this
     * @ensures a 1 x this.numberOfColumns corresponding to for i is returned
     */
    Matrix row(int i);

    /**
     * Creates a new row of 0.0's for this after its final row.
     *
     * @requires this is a matrix and not null.
     * @ensures a new row of 0.0's is added to this after the last one.
     */
    void appendRow();

    /**
     * Creates a new row of 0.0's for this after its final row.
     *
     * @requires this is a matrix and not null.
     * @ensures a new column of 0.0's is added to this after the last one
     */
    void appendColumn();

    /**
     * Removes the final column of this and returns it as a 1 x
     * this.numberOfRows Matrix.
     *
     * @return Matrix as described above.
     * @requires this.numbersOfRows >= 1
     * @ensures the last row of this matrix is removed and returned as a 1 x
     *          this.numberOfColumns Matrix.
     */
    Matrix removeLastRow();

    /**
     * Removes the final column of this and returns it as a 1 x
     * this.numberOfRows Matrix.
     *
     * @return Matrix as described above.
     * @requires this.numberOfColumns >= 1
     * @ensures the last columns of this matrix is removed and returned as a
     *          this.numberOfRows x 1 matrix.
     */
    Matrix removeLastColumn();

    /**
     * Swaps two rows in this.
     *
     * @param row1
     *            Index for first row.
     * @param row2
     *            Index for second row.
     * @requires this is not null. row1 and row2 are valid indices for this.
     * @ensures the two rows values are swapped in identical order. Note that a
     *          row can be switched with itself, in which case its values are
     *          the same.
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
     * @requires this is not null; rowToAddTo and rowToAdd are valid indices.
     * @ensures the row specified by index rowToAddTo has rowToAdd's values
     *          added according to linear algebra definitions for adding two
     *          rows.
     */
    void addRows(int rowToAddTo, int rowToAdd);

    /**
     * Adds a row to another that is not within the matrix.
     *
     * @param rowToAddTo
     *            row being added to
     * @param row
     *            row being added
     * @requires row is of size 1 x this.numberOfColumns
     * @ensures row is added to the row specified by rowToAddTo.
     */
    void addRows(int rowToAddTo, Matrix row);

    /**
     *
     * Subtracts one row (rowToSubtract) from another (rowToSubtractFrom).
     *
     * @param rowToSubtractFrom
     *            Index for row being subtracted from.
     *
     * @param rowToSubtract
     *            Index for row that will be subtracted.
     * @requires this is not null; rowToSubtractFrom and rowToSubtract are
     *           empty.
     * @ensures the row specified by rowToSubtractFrom has rowToSubtract's items
     *          subtracted from it.
     */
    void subtractRows(int rowToSubtractFrom, int rowToSubtract);

    /**
     *
     * Multiplies a row at index i by some double, factor.
     *
     * @param i
     *
     * @param factor
     * @requires i is a valid row index for this
     * @ensures each item in row i is multiplied by factor
     */
    void multiplyRow(int i, double factor);

    /**
     *
     * Adds a matrix, m, to this.
     *
     * @param m
     *            Matrix being added to this.
     * @requires this and m have the same dimensions.
     * @ensures each element from m is added to the corresponding element in
     *          this in accordance with conventions of linear algebra.
     */
    void add(Matrix m);

    /**
     * Multiplies this my another matrix m.
     *
     * @param m
     *            Matrix to be multiplied.
     * @return The product of multiplying this by m.
     * @requires this.numberOfRows == this.numberOfColumns
     * @ensures a new matrix is returns that is the product of this and m,
     *          following conventions of linear algebra.
     */
    Matrix multiply(Matrix m);

}
