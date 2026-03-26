package adjacencylist;

public class Graph {
    private Edge[] graph; // adjacency list for this graph

    // Static nested class Edge
    public static class Edge { // Class Edge
        private int neighbor; // id of the neighbor (id of the destination node)
        private Edge next; // reference to the next "edge"

        public Edge(int neighbor) {
            this.neighbor = neighbor;
            next = null;
        }
    } // class Edge

    public Graph(int numVertices) {
        graph = new Edge[numVertices];
    }

    /**
     * Return the number of vertices in the graph
     * @return number of vertices
     */
    public int getNumVertices() {
        return graph.length;
    }

    /**
     * Adds the given edge as an outgoing edge for the given vertex.
     * Modifies the adjacency list.
     *
     * @param vertexId id of the vertex
     * @param edge     outgoing edge
     *                 Do not modify.
     */
    public void addEdge(int vertexId, Edge edge) {
        Edge head = graph[vertexId]; // head of the linked list for this  node
        graph[vertexId] = edge; // insert in front
        if (head != null) {
            edge.next = head;
        }
    }

    /**
     * Print nodes that have no outgoing edges
     */
    public void printNodesWithoutOutgoingEdges() {
        // FILL IN CODE:

    }

    /**
     * Print all the vertices we can directly reach from a given vertex
     * by following outgoing edges
     * @param vertexId vertex
     */
    public void printNeighbors(int vertexId) {
        Edge curr = graph[vertexId]; // linked list of outgoing edges for this vertex
        // FILL IN CODE:


    }

    /**
     * Print nodes that have no incoming edges from other nodes
     */
    public void printNodesWithoutIncomingEdges() {
        // FILL IN CODE:

    }

    /**
     * Print incoming edges - edges that point to a vertex.
     * Ex: Suppose the vertex is 0, and there is an edge.
     * @param vertexId vertex
     */
    public void printIncomingEdges(int vertexId) {
        // Print incoming edges
        // An incoming edge is an edge that comes from some other vertex to vertexId
        // FILL IN CODE:

    }

}


