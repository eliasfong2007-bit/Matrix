import components.simplewriter.SimpleWriter;

/**
 * Secondary Methods for Matrix interface. MatrixSecondary
 */
public abstract class MatrixSecondary implements Matrix {

    /**
     * Returns a string representation of this.
     *
     * @see java.lang.Object#toString()
     * @return String representation of this.
     * @requires this is of class Matrix.
     * @ensures a string representation of this is output.
     */
    @Override
    public String toString() {
        String result = "";
        assert this != null : "This is null";
        for (int i = 1; i <= this.numberOfRows(); i++) {
            for (int j = 1; j <= this.numberOfColumns(); j++) {
                result += Double.toString(this.entry(i, j)) + ", ";
            }
            result += "/";
        }
        return result;
    }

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
    public boolean equals(Object o) {
        if (o == this) {
            return true;
        }
        if (o == null) {
            return false;
        }
        if (!(o instanceof Matrix)) {
            return false;
        }
        Matrix m = (Matrix) o;
        if (!(m.numberOfRows() == this.numberOfRows())
                || !(m.numberOfColumns() == this.numberOfColumns())) {
            return false;
        }

        for (int i = 1; i <= this.numberOfRows(); i++) {
            for (int j = 1; j <= this.numberOfColumns(); j++) {
                if (!(this.entry(i, j) == m.entry(i, j))) {
                    return false;
                }
            }
        }

        return true;
    }

    /**
     * Generates a hashCode for a matrix.
     *
     * @return An integer for hashing. Algorithm tries to ensure they are
     *         spread.
     * @requires this is not null
     * @ensures a hashCode is output for this.
     */
    @Override
    public int hashCode() {
        return this.toString().hashCode();
    }

    /**
     * Pretty prints this.
     *
     * @param out
     * @requires this is of class Matrix and not null
     * @ensures this is pretty-printed to specified SimpleWriter
     */
    @Override
    public void prettyPrint(SimpleWriter out) {
        for (int i = 1; i <= this.numberOfRows(); i++) {
            out.println(this.row(i).toString());
        }
    }

    /**
     * Returns a 1 x this.numberOfColumns matrix representing the row at
     * specified index i.
     *
     * @param i
     * @return Matrix as described above.
     * @requires i is a valid row index of this
     * @ensures a 1 x this.numberOfColumns corresponding to for i is returned
     */
    @Override
    public Matrix row(int i) {
        Matrix result = this.newInstance();
        while (result.numberOfColumns() < this.numberOfColumns()) {
            result.appendColumn();
        }
        for (int k = 1; k <= this.numberOfColumns(); k++) {
            result.setEntry(1, k, this.entry(i, k));
        }
        return result;
    }

    /**
     * Creates a new row of 0.0's for this after its final row.
     *
     * @requires this is a matrix and not null.
     * @ensures a new row of 0.0's is added to this after the last one.
     */
    @Override
    public void appendRow() {
        this.createRow(this.numberOfRows() + 1);
    }

    /**
     * Creates a new row of 0.0's for this after its final row.
     *
     * @requires this is a matrix and not null.
     * @ensures a new column of 0.0's is added to this after the last one
     */
    @Override
    public void appendColumn() {
        this.createColumn(this.numberOfColumns() + 1);
    }

    /**
     * Removes the final column of this and returns it as a 1 x
     * this.numberOfRows Matrix.
     *
     * @return Matrix as described above.
     * @requires this.numbersOfRows >= 1
     * @ensures the last row of this matrix is removed and returned as a 1 x
     *          this.numberOfColumns Matrix.
     */
    @Override
    public Matrix removeLastRow() {
        return this.removeRow(this.numberOfRows());
    }

    /**
     * Removes the final column of this and returns it as a 1 x
     * this.numberOfRows Matrix.
     *
     * @return Matrix as described above.
     * @requires this.numberOfColumns >= 1
     * @ensures the last columns of this matrix is removed and returned as a
     *          this.numberOfRows x 1 matrix.
     */
    @Override
    public Matrix removeLastColumn() {
        return this.removeColumn(this.numberOfColumns());
    }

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
    @Override
    public void swapRows(int row1, int row2) {
        assert this != null : "Violation of: this is not null";
        Matrix holderRow = this.row(row2);
        for (int k = 1; k <= this.numberOfColumns(); k++) {
            this.setEntry(row2, k, this.entry(row1, k));
        }
        for (int k = 1; k <= this.numberOfColumns(); k++) {
            this.setEntry(row1, k, holderRow.entry(1, k));
        }
        holderRow.clear();
    }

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
    @Override
    public void addRows(int rowToAddTo, int rowToAdd) {
        assert this != null : "Violation of: this is not null";
        assert this
                .numberOfRows() != 0 : "Violation of: this is not an empty matrix";
        for (int k = 1; k <= this.numberOfColumns(); k++) {
            this.setEntry(rowToAddTo, k,
                    this.entry(rowToAddTo, k) + this.entry(rowToAdd, k));
        }
    }

    //TODO - implement test for this method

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
    @Override
    public void addRows(int rowToAddTo, Matrix row) {
        for (int k = 1; k <= this.numberOfColumns(); k++) {
            this.setEntry(rowToAddTo, k,
                    this.entry(rowToAddTo, k) + row.entry(1, k));
        }
    }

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
    @Override
    public void subtractRows(int rowToSubtractFrom, int rowToSubtract) {
        assert this != null : "Violation of: this is not null";
        assert this.numberOfRows() != 0 : "Violation of: this is not empty";
        for (int k = 1; k <= this.numberOfColumns(); k++) {
            this.setEntry(rowToSubtractFrom, k, this.entry(rowToSubtractFrom, k)
                    - this.entry(rowToSubtract, k));
        }
    }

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
    @Override
    public void multiplyRow(int i, double factor) {
        assert this != null : "Violation of: this is not null";
        assert this.numberOfRows() != 0 : "Violation of: this is not empty";
        for (int k = 1; k <= this.numberOfColumns(); k++) {
            this.setEntry(i, k, this.entry(i, k) * factor);
        }
    }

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
    @Override
    public void add(Matrix m) {
        assert this != null : "Violation of: this is not null";
        assert this.numberOfRows() == m
                .numberOfRows() : "Violation of: this and m have the same dimensions";
        assert this.numberOfColumns() == m
                .numberOfColumns() : "Violation of: this and m have the same dimensions";
        for (int i = 1; i <= this.numberOfRows(); i++) {
            for (int j = 1; j <= this.numberOfColumns(); j++) {
                this.setEntry(i, j, this.entry(i, j) + m.entry(i, j));
            }
        }
    }

    /**
     * Multiplies this my another matrix m.
     *
     * @param m
     *            Matrix to be multiplied.
     * @return The product of multiplying this by m.
     * @requires this.numberOfRows == m.numberOfColumns
     * @ensures a new matrix is returns that is the product of this and m,
     *          following conventions of linear algebra.
     */
    @Override
    public Matrix multiply(Matrix m) {
        assert this != null : "Violation of: this is not null";
        assert this.numberOfRows() == m
                .numberOfColumns() : "Violation of this.numberOfRows()"
                        + " == m.numberOfColumns()";
        // Create empty return matrix
        Matrix result = this.newInstance();
        // Build an empty (zero-filled) result of the right size
        while (result.numberOfRows() < this.numberOfRows()) {
            result.appendRow();
        }
        while (result.numberOfColumns() < m.numberOfColumns()) {
            result.appendColumn();
        }
        // Find value of each entry by calculated corresponding dot products
        for (int i = 1; i <= result.numberOfRows(); i++) {
            for (int j = 1; j <= result.numberOfColumns(); j++) {
                result.setEntry(i, j,
                        this.dotProduct(this.row(i), m.column(j)));
            }
        }
        return result;
    }

    /**
     * Helper method for multiply method for matrices. Calculates the dot
     * product of a row and column.
     *
     * @param row
     * @param column
     * @return The double value for the dot product.
     */
    private double dotProduct(Matrix row, Matrix column) {
        double result = 0;
        for (int k = 1; k <= row.numberOfColumns(); k++) {
            result += (row.entry(1, k) * column.entry(k, 1));
        }
        return result;
    }
}
