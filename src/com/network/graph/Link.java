package com.network.graph;

public class Link {
    public Link(Router target,int latency,int bandwidth) {
        this.target = target;
        this.latency = latency;
        this.bandwidth = bandwidth;
    }
    Router target;
    int latency;
    int bandwidth;
}
