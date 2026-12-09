
// TODO - Write shit up top, including convention and correspondence.

import components.sequence.Sequence;
import components.sequence.Sequence1L;

/**
 * To appease my IDE overlords. Matrix1L
 */
public class Matrix1L extends MatrixSecondary {

    /*
     * Representation fields -----------------------------------------
     */

    /**
     * Representation of our Matrix.
     */
    private Sequence<Sequence<Double>> matrix;

    /**
     * Field for number of rows for matrix representation.
     */
    private int numberOfRows;

    /**
     * Field for number of columns for matrix representation.
     */
    private int numberOfColumns;

    /*
     * Private methods for representation -------------------------------
     */

    /**
     * Creates new representation for Matrix.
     */
    private void createNewRep() {
        this.matrix = new Sequence1L<Sequence<Double>>();
        this.numberOfColumns = 0;
        this.numberOfRows = 0;
    }

    /**
     * Public no argument constructor for Matrix1L.
     */
    public Matrix1L() {
        this.createNewRep();
    }

    /*
     * Methods inherited from standard
     * ------------------------------------------
     */

    /**
     * Implementation for newInstance from standard on Matrix1L.
     *
     * @see components.standard.Standard#newInstance()
     */
    @Override
    public final Matrix newInstance() {
        try {
            return this.getClass().getConstructor().newInstance();
        } catch (ReflectiveOperationException e) {
            throw new AssertionError(
                    "Cannot construct object of type " + this.getClass());
        }
    }

    /**
     * Transfers the representation from source into this.
     *
     * @param source
     * @clears source
     */
    @Override
    public final void transferFrom(Matrix source) {
        assert source != null : "Violation of: source is not null";
        assert source != this : "Violation of: source is not this";
        Matrix1L localSource = (Matrix1L) source;
        this.matrix = localSource.matrix;
        this.numberOfRows = localSource.numberOfRows;
        this.numberOfColumns = localSource.numberOfColumns;
        localSource.createNewRep();
    }

    /**
     * Clears matrix representation.
     */
    @Override
    public final void clear() {
        this.createNewRep();
    }

    /*
     * Kernel methods ------------------------------
     */

    /**
     * Returns the number of rows in this.
     *
     * @return Number of rows this has.
     * @requires this is not null
     * @ensures the number of rows of this is returned.
     */
    @Override
    public int numberOfRows() {
        return this.numberOfRows;
    }

    /**
     * Returns the number of columns in this.
     *
     * @return Number of columns this has.
     * @requires this is not null
     * @ensures an integer representing the number of columns of this is
     *          returned
     */
    @Override
    public int numberOfColumns() {
        return this.numberOfColumns;
    }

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
    @Override
    public Matrix column(int j) {
        Matrix1L result = new Matrix1L();
        result.numberOfColumns = 1;
        while (result.numberOfRows < this.numberOfRows) {
            result.matrix.add(0, new Sequence1L<Double>());
            result.numberOfRows++;
        }
        for (int i = 1; i <= this.numberOfRows; i++) {
            result.matrix.entry(i - 1).add(0,
                    this.matrix.entry(i - 1).entry(j - 1));
        }
        return result;
    }

    /**
     * Creates a new row of 0.0's for this at a specified index i.
     *
     * @param i
     * @requires 1 <= i && i <= this.numberOfRows + 1; this is not null
     * @ensures a new row of 0.0's is inserted at the specified index i.
     */
    @Override
    public void createRow(int i) {
        assert 1 <= i && i <= this.numberOfRows + 1 : "Invalid index input";
        if (this.numberOfRows > 0) {
            Sequence<Double> row = this.matrix.entry(0).newInstance();
            for (int k = 0; k < this.matrix.entry(0).length(); k++) {
                row.add(k, 0.0);
            }
            this.matrix.add(i - 1, row);
        } else {
            this.matrix.add(i - 1, new Sequence1L<Double>());
            this.matrix.entry(i - 1).add(0, 0.0);
            this.numberOfColumns++;
        }
        this.numberOfRows++;
    }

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
    @Override
    public Matrix removeRow(int i) {
        Matrix1L result = new Matrix1L();
        result.numberOfRows = 1;
        result.numberOfColumns = this.numberOfColumns;
        Sequence<Double> removedRow = this.matrix.remove(i - 1);
        result.matrix.add(0, removedRow);
        this.numberOfRows--;
        if (this.numberOfRows == 0) {
            this.numberOfColumns = 0;
        }
        return result;
    }

    /**
     * Creates a new column at the specified index j.
     *
     * @param j
     * @requires 1 <= j && j <= this.numberOfColumns + 1; this is not null.
     * @ensures a column of 0.0's is placed at index j of this.
     */
    @Override
    public void createColumn(int j) {
        if (this.numberOfRows > 0) {
            for (int i = 0; i < this.numberOfRows; i++) {
                this.matrix.entry(i).add(j - 1, 0.0);
            }
        } else {
            this.matrix.add(0, new Sequence1L<Double>());
            this.matrix.entry(0).add(0, 0.0);
            this.numberOfRows++;
        }
        this.numberOfColumns++;
    }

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
    @Override
    public Matrix removeColumn(int j) {
        Matrix1L result = new Matrix1L();
        while (result.numberOfRows < this.numberOfRows) {
            result.matrix.add(0, new Sequence1L<Double>());
            result.numberOfRows++;
        }
        result.numberOfColumns = 1;
        for (int i = 1; i <= this.numberOfRows; i++) {
            result.matrix.entry(i - 1).add(0,
                    this.matrix.entry(i - 1).remove(j - 1));
        }
        this.numberOfColumns--;
        if (this.numberOfColumns == 0) {
            this.numberOfRows = 0;
        }
        return result;
    }

    /**
     * Returns the value of an entry of this at coordinates i, j.
     *
     * @param i
     * @param j
     * @return Returns value as described above.
     * @requires i and j are both valid index inputs for this; this != null
     * @ensures the entry at index i, j is returned
     */
    @Override
    public double entry(int i, int j) {
        return this.matrix.entry(i - 1).entry(j - 1);
    }

    /**
     * Changes the value of an entry of this at coordinates i, j.
     *
     * @param i
     * @param j
     * @param value
     */
    @Override
    public void setEntry(int i, int j, double value) {
        this.matrix.entry(i - 1).replaceEntry(j - 1, value);
    }

}
