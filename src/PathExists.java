import components.simplereader.SimpleReader;
import components.simplereader.SimpleReader1L;
import components.simplewriter.SimpleWriter;
import components.simplewriter.SimpleWriter1L;

/**
 * Application of Matrix component. Takes a matrix component representing an
 * adjecency matrix for a graph. Determines whether a path exists from one
 * vertex to another. pathExists
 */
public final class PathExists {

    /**
     * Private constructor to prevent instantiation.
     */
    private PathExists() {

    }

    /**
     * Determines whether a path exists given an adjacency matrix.
     *
     * @param m
     * @param startingVertex
     * @param endingVertex
     * @return Whether or not a path exists between two matrices.
     */
    private static boolean determinePathExists(Matrix m, int startingVertex,
            int endingVertex) {
        int iterationsNeeded = m.numberOfRows() - 1;
        Matrix copyMatrix = m.newInstance();
        while (copyMatrix.numberOfRows() < m.numberOfRows()) {
            copyMatrix.appendRow();
        }
        while (copyMatrix.numberOfColumns() < copyMatrix.numberOfColumns()) {
            copyMatrix.appendColumn();
        }
        for (int i = 1; i <= m.numberOfRows(); i++) {
            for (int j = 1; j <= m.numberOfColumns(); j++) {
                copyMatrix.setEntry(i, j, m.entry(i, j));
            }
        }

        for (int k = 0; k < iterationsNeeded; k++) {
            m.multiply(copyMatrix);
        }

        if (m.entry(startingVertex, endingVertex) != 0) {
            return true;
        }

        return false;
    }

    /**
     * Main method for the pathExists component.
     *
     * @param args
     */
    public static void main(String[] args) {
        SimpleReader in = new SimpleReader1L();
        SimpleWriter out = new SimpleWriter1L();
        out.println("Lets assemble the adjacency matrix!");
        out.print("How many vertices are in this matrix: ");
        int numOfVertices = in.nextInteger();
        out.println();
        Matrix m = new Matrix1L();
        while (m.numberOfRows() < numOfVertices) {
            m.appendRow();
        }
        while (m.numberOfColumns() < numOfVertices) {
            m.appendColumn();
        }
        boolean pathExists = false;
        boolean continueMakingMatrix = true;
        while (continueMakingMatrix) {
            out.println("Here is the current adjacency matrix: ");
            m.prettyPrint(out);
            out.print("Would you like to add an edge? [y/n]: ");
            boolean input = false;
            if (in.nextLine().equals("y")) {
                input = true;
            }
            if (input) {
                out.print("Vertex start: ");
                int i = in.nextInteger();
                out.println();
                out.print("Edge points too?: ");
                int j = in.nextInteger();
                out.println();
                m.setEntry(i, j, 1);
            }
            out.print("Starting vertex?: ");
            int startingVertex = in.nextInteger();
            out.println();
            out.print("Destination?: ");
            int endingVertex = in.nextInteger();
            out.println();
            pathExists = determinePathExists(m, startingVertex, endingVertex);
        }
        if (pathExists) {
            out.print("a path does exist!");
        } else {
            out.print("A path doesn't exist :(");
        }
    }

}
