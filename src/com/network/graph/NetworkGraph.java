package com.network.graph;

import java.util.*;

public class NetworkGraph {

    class NodeDistance {
        String routerId;
        int totalLatency;
        public NodeDistance(String routerId,int totalLatency) {
            this.routerId = routerId;
            this.totalLatency = totalLatency;
        }
    }

    Map<String,Router> routers;

    public NetworkGraph() {
        routers = new HashMap<>();
    }

    public void addConnection(Router a, Router b, int latency,int bandwidth){
        Link link = new Link(b,latency,bandwidth);
        a.addNeighbour(link);
        routers.put(a.id,a);

        Link link2 = new Link(a,latency,bandwidth);
        b.addNeighbour(link2);
        routers.put(b.id,b);
    }

    public List<String> findShortestPath(String startId, String endId) {
        Map<String,Integer> distances = new HashMap<>();
        Map<String,String> parents = new HashMap<>();

        PriorityQueue<NodeDistance> pq = new PriorityQueue<>(Comparator.comparingInt(n -> n.totalLatency));

        for(String router : routers.keySet()) {
            distances.put(router,Integer.MAX_VALUE);
        }
        distances.put(startId,0);
        pq.add(new NodeDistance(startId,0));

        while(!pq.isEmpty()) {
            NodeDistance current = pq.poll();
            if(current.routerId.equals(endId)) {
                break;
            }

            if(current.totalLatency > distances.get(current.routerId)) {
                continue;
            }
            String u = current.routerId;
            for(Link neighbour : routers.get(current.routerId).neighbours) {
                String v = neighbour.target.id;
                int weight = neighbour.latency;
                int newDistance = distances.get(u) + neighbour.latency;

                if(newDistance < distances.get(v)){
                    distances.put(v,newDistance);
                    parents.put(v,u);
                    pq.add(new NodeDistance(v,newDistance));
                }
            }
        }
        return reconstruct(parents,startId,endId);
    }

    public List<String> reconstruct(Map<String,String> parents,String start , String end) {
        List<String> path = new LinkedList<>();
        String crawl = end;

        if(!parents.containsKey(end) && !start.equals(end)){
            return path;
        }

        while(crawl != null) {
            path.addFirst(crawl);
            crawl = parents.get(crawl);
        }

        return path;
    }

    public boolean isConnected() {
        if(routers.isEmpty()) return true;
        Set<String> visited = new HashSet<>();
        Queue<String> queue = new LinkedList<>();

        String startId = routers.keySet().iterator().next();
        visited.add(startId);
        queue.add(startId);

        while(!queue.isEmpty()) {
            String v = queue.poll();
            for(Link neighbour : routers.get(v).neighbours) {
                String connectedNode = neighbour.target.id;
                if(!visited.contains(connectedNode)){
                    visited.add(connectedNode);
                    queue.add(connectedNode);
                }
            }
        }
        return routers.size() == visited.size();
    }
}
