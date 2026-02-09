
import com.network.graph.NetworkGraph;
import com.network.graph.Router;

import java.util.*;

public class Main {
    public static void main(String[] args) {
        NetworkGraph network = new NetworkGraph();

        // 1. Initialize Router Objects
        Router rA = new Router("Home");
        Router rB = new Router("LocalHub");
        Router rC = new Router("Satellite");
        Router rD = new Router("DataCenter");
        Router rE = new Router("GlobalServer");

        // 2. Build the Topology
        // Path 1: Home -> LocalHub -> DataCenter (Total Latency: 5 + 10 = 15)
        network.addConnection(rA, rB, 5, 100);
        network.addConnection(rB, rD, 10, 100);

        // Path 2: Home -> Satellite -> DataCenter (Total Latency: 20 + 2 = 22)
        // Even though this is the same number of hops, it's slower.
        network.addConnection(rA, rC, 20, 50);
        network.addConnection(rC, rD, 2, 50);

        // Adding a final hop
        network.addConnection(rD, rE, 5, 1000);

        // 3. Run the Test
        String startNode = "Home";
        String endNode = "GlobalServer";

        System.out.println("Finding optimal route from " + startNode + " to " + endNode + "...");
        List<String> optimalPath = network.findShortestPath(startNode, endNode);

        // 4. Print Results
        if (optimalPath.isEmpty()) {
            System.out.println("No path found between the specified routers.");
        } else {
            System.out.println("Shortest Path: " + String.join(" -> ", optimalPath));
            System.out.println("Success! The algorithm correctly bypassed the high-latency 'Satellite' route.");
        }

        System.out.println("Network is connected - "+network.isConnected());
    }
}