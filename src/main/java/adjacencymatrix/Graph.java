package adjacencymatrix;

import java.util.Stack;

/**
 * A directed graph represented using an adjacency matrix.
 * If adjacencyMatrix[i][j] is 1, then there is an edge that goes from i to j.
 */
public class Graph {
    private int[][] adjacencyMatrix;

    /**
     * Constructor
     * @param n number of nodes
     */
    public Graph(int n) {
        adjacencyMatrix = new int[n][n];
    }

    /** Add an edge from node n1 to node n2
     *
     * @param n1 node n1
     * @param n2 node n2
     */
    public void addEdge(int n1, int n2) {
        adjacencyMatrix[n1][n2] = 1;
    }

    /**
     * Print nodes that have no outgoing edges
     */
    public void printNodesWithoutOutgoingEdges() {
        for (int i = 0 ; i < adjacencyMatrix.length; i++) { // go through all nodes
           // FILL IN CODE:

        }
    }

    /**
     * Print nodes that have no incoming edges from other nodes
     */
    public void printNodesWithoutIncomingEdges() {
        for (int i = 0; i < adjacencyMatrix.length; i++) { // go through all nodes
            // FILL IN CODE:


        }
    }

    /** A helper method for dfsMain - runs DFS once from the given source vertex
     *
     * @param vertex source vertex
     * @param visited an array, where for each vertex id we store true if it has been visited,
     * and false otherwise
     */
    public void dfs(int vertex, boolean[] visited) {
        visited[vertex] = true;
        System.out.println(vertex);
        // Iterate over outgoing edges of this vertex
        // For each edge, get the neighbor, and if it has not been visited, call dfs recursively on the neighbor


    }

    /**
     * Iterative DFS implementation that uses a stack.
     * @param vertex source vertex
     * @param addedToStack array that stores true for each vertex id that has been already added to the stack, and false otherwise
     */
    public void dfsWithStack(int vertex, boolean[] addedToStack) {
        Stack<Integer> stack = new Stack<>();
        stack.push(vertex); // push the source vertex onto the stack
        addedToStack[vertex] = true;

        // As long as stack is not empty, repeat:
        // pop the vertex from the stack, mark it as "addedToStack" and print it
        // iterate over the neighbors
        // if the neighbor has not been added to the stack, push it onto the stack


    }


    /** Runs dfs starting from each vertex that has not been visited.
     * Makes sure all vertices are visited (may involve running dfs several times).
     * If the graph is connected, it would be enough to run dfs once.
     */
    public void dfsMain() {
        boolean visited[]  = new boolean[adjacencyMatrix.length];
        for (int i = 0; i < visited.length; i++) {
            if (!visited[i])
                dfs(i, visited);
                // dfsWithStack(i, visited); // instead of calling recursive dfs, we could call dfsWithStack
        }
    }
}
