package com.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;

public class Cube {

    private String cubeId;
    private String[] faces; // array of length 6 with 1 color in each index
    private List<Edge> edges;
    private static final String[] colors = { "R", "G", "B", "W" };

    private static final int[][] opposites = { { 0, 4 }, { 1, 3 }, { 2, 5 } };

    public Cube(String cubeId, String[] faces) {
        if (faces.length != 6) {
            throw new IllegalArgumentException("Cube must have 6 faces");
        }
        for (String face : faces) {
            if (!(Arrays.asList(colors).contains(face))) {
                throw new IllegalArgumentException("Color must be Red, Blue, Green, or White");
            }
        }
        this.cubeId = cubeId;
        this.faces = faces.clone();
        makeEdges();
    }

    public String getId() {
        return cubeId;
    }

    public String[] getFaces() {
        return faces.clone();
    }

    public String getFace(int index) {
        return faces[index];
    }

    public int[][] getOppositePairs() {
        return opposites;
    }

    private void makeEdges() {
        edges = new ArrayList<>();
        for (int i = 0; i < opposites.length; i++) {
            int fromFace = opposites[i][0];
            int toFace = opposites[i][1];

            String fromColor = faces[fromFace];
            String toColor = faces[toFace];
            String edgeId = cubeId + "E" + i;

            edges.add(new Edge(edgeId, fromColor, toColor, cubeId, fromFace, toFace));
        }
    }

    public List<Edge> getEdges() {
        return edges;
    }

}