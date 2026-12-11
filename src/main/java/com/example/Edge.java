package com.example;

public class Edge {
    public final String fromColor;
    public final String toColor;
    public final String cubeId;
    public final int fromFace;
    public final int toFace;
    public final String edgeId;

    public Edge(String edgeId, String fromColor, String toColor, String cubeId, int fromFace, int toFace) {
        // check that edges are only made for opposite sides
        if (!checkOpposites(fromFace, toFace)) {
            throw new IllegalArgumentException("Edges can only exits among opposite faces");
        }
        this.edgeId = edgeId;
        this.fromColor = fromColor;
        this.toColor = toColor;
        this.cubeId = cubeId;
        this.fromFace = fromFace;
        this.toFace = toFace;
    }

    public String toString() {
        return "Cube " + cubeId + ": " + fromColor + " -> " + toColor;
    }

    private boolean checkOpposites(int fromFace, int toFace) {
        int[][] opposites = { { 0, 4 }, { 1, 3 }, { 2, 5 } };
        for (int[] pair : opposites) {
            if ((pair[0] == fromFace && pair[1] == toFace) ||
                    (pair[1] == fromFace && pair[0] == toFace)) {
                return true;
            }
        }
        return false;
    }

    public String getEdgeId() {
        return edgeId;
    }

    public String getFromColor() {
        return fromColor;
    }

    public String getToColor() {
        return toColor;
    }

    public String getCubeId() {
        return cubeId;
    }

    public int getFromFace() {
        return fromFace;
    }

    public int getToFace() {
        return toFace;
    }
}