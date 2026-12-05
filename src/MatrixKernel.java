import components.standard.Standard;

/**
 * Interface for Matrix Kernel. Note that as a package wide convention row and
 * column indices begin at 1 rather than zero to adhere to typical math
 * conventions. MatrixKernel
 */
public interface MatrixKernel extends Standard<Matrix> {

    /**
     * Returns the number of rows in this.
     *
     * @return Number of rows this has.
     * @requires this is not null
     * @ensures an integer representing the number of rows of this is returned.
     */
    int numberOfRows();

    /**
     * Returns the number of columns in this.
     *
     * @return Number of columns this has.
     * @requires this is not null
     * @ensures an integer representing the number of columns of this is
     *          returned
     */
    int numberOfColumns();

    /**
     * Returns a this.numberOfRows x 1 matrix representing the row at specified
     * index j.
     *
     * @param j
     *            Index for column to be returned.
     *
     * @return Matrix as described above.
     * @requires this is not null; j in a valid column index of this.
     * @ensures a this.numberOfRows x 1 matrix is returned containing the values
     *          of the columns specified by the index j.
     */
    Matrix column(int j);

    /**
     * Creates a new row of 0.0's for this at a specified index i.
     *
     * @param i
     * @requires 1 <= i && i <= this.numberOfRows + 1; this is not null
     * @ensures a new row of 0.0's is inserted at the specified index i.
     */
    void createRow(int i);

    /**
     * Removes the row at specified index i from this and returns it as a 1 x
     * this.numberOfColumns Matrix.
     *
     * @param i
     * @return Matrix as described above.
     * @requires i is a valid index of this; this is not null.
     * @ensures a matrix of 1 x this.numberOfColumns dimension corresponding to
     *          to entries of row at index i is returned.
     */
    Matrix removeRow(int i);

    /**
     * Creates a new column at the specified index j.
     *
     * @param j
     * @requires 1 <= j && j <= this.numberOfColumns + 1; this is not null.
     * @ensures a column of 0.0's is placed at index j of this.
     */
    void createColumn(int j);

    /**
     * Removes the column at specified index j and returns it as a 1 x
     * this.numberOfRows Matrix.
     *
     * @param j
     * @return Matrix as described above.
     * @requires j is a valid index of this; this != null
     * @ensures the column specified by index j is removed and returned with the
     *          exact same dimensions.
     */
    Matrix removeColumn(int j);

    /**
     * Returns the value of an entry of this at coordinates i, j.
     *
     * @param i
     * @param j
     * @return Returns value as described above.
     * @requires i and j are both valid index inputs for this; this != null
     * @ensures the entry at index i, j is returned
     */
    double entry(int i, int j);

    /**
     * Changes the value of an entry of this at coordinates i, j.
     *
     * @param i
     * @param j
     * @param value
     * @requires this != null; i and j are valid index inputs.
     * @ensures the entry at i, j of this is changed to value.
     */
    void setEntry(int i, int j, double value);

}
