package com.network.graph;

import java.util.ArrayList;
import java.util.List;

public class Router {
    String id;
    List<Link> neighbours;

    public Router(String id) {
        this.id = id;
        neighbours = new ArrayList<>();
    }

    public void addNeighbour(Link link) {
        neighbours.add(link);
    }
}
