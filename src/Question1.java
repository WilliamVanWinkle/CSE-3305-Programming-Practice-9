import java.util.*;
public class Question1 {
    //Sourced from https://www.geeksforgeeks.org/implementing-generic-graph-in-java/#
    static class myGraph<T> {
        private Map<T, List<T> > map = new HashMap<>();

        public void addVertex(T s){
            map.put(s, new LinkedList<T>());
        }

        public void addEdge(T source, T destination, boolean bidirectional) {
            if (!map.containsKey(source))
                addVertex(source);

            if (!map.containsKey(destination))
                addVertex(destination);

            map.get(source).add(destination);
            if (bidirectional == true) {
                map.get(destination).add(source);
            }
        }

        @Override public String toString(){
            StringBuilder builder = new StringBuilder();

            for (T v : map.keySet()) {
                builder.append(v.toString() + ": ");
                for (T w : map.get(v)) {
                    builder.append(w.toString() + " ");
                }
                builder.append("\n");
            }

            return (builder.toString());
        }

        public void getVertexCount() {
            System.out.println("The number of vertices in myGraph: " + map.keySet().size());
        }
    }

    public static void main(String[] args){
        // Vertices array for mygraph in figure above
        String[] vertices = {"Seattle", "San Francisco", "Los Angeles", "Denver", "Kansas City", "Chicago", "Boston", "New York", "Atlanta", "Miami", "Dallas", "Houston"};

        // Edge array for mygraph in figure above
        int[][] edges = {
                {0, 1}, {0, 3}, {0, 5},
                {1, 0}, {1, 2}, {1, 3},
                {2, 1}, {2, 3}, {2, 4}, {2, 10},
                {3, 0}, {3, 1}, {3, 2}, {3, 4}, {3, 5},
                {4, 2}, {4, 3}, {4, 5}, {4, 7}, {4, 8}, {4, 10},
                {5, 0}, {5, 3}, {5, 4}, {5, 6}, {5, 7},
                {6, 5}, {6, 7},
                {7, 4}, {7, 5}, {7, 6}, {7, 8},
                {8, 4}, {8, 7}, {8, 9}, {8, 10}, {8, 11},
                {9, 8}, {9, 11},
                {10, 2}, {10, 4}, {10, 8}, {10, 11},
                {11, 8}, {11, 9}, {11, 10}
        };

        myGraph<String> myGraph = new myGraph<String>();
        Scanner scan = new Scanner(System.in);

        for (int i = 0; i < vertices.length; i++) {
            myGraph.addVertex(vertices[i]);
        }



        System.out.println(myGraph);

        myGraph.getVertexCount();
        System.out.println();

        System.out.print("Please enter a number to check vertex: ");
        int vertex = scan.nextInt();

        System.out.println("The vertex with index " + vertex + " is: " + vertices[vertex]);
    }
}
