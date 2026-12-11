package com.example;

import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class Solution {
    private static final int[] INTERNAL_TO_INPUT_FACE = { 4, 3, 0, 2, 5, 1 };

    private final List<Edge> firstCycle;
    private final List<Edge> secondCycle;

    public Solution(List<Edge> firstCycle, List<Edge> secondCycle) {
        this.firstCycle = firstCycle;
        this.secondCycle = secondCycle;
    }

    public List<Edge> getFirstCycle() {
        return firstCycle;
    }

    public List<Edge> getSecondCycle() {
        return secondCycle;
    }

    public int[][] getFacesOrdered() {
        Map<String, Boolean> firstCycleFlips = getCycleFlips(firstCycle);
        Map<String, Boolean> secondCycleFlips = getCycleFlips(secondCycle);
        Map<String, Edge> secondEdgesByCube = new HashMap<>();
        for (Edge edge : secondCycle) {
            secondEdgesByCube.put(edge.getCubeId(), edge);
        }

        boolean[][] edgeFlips = new boolean[firstCycle.size()][2];
        for (int i = 0; i < firstCycle.size(); i++) {
            Edge firstEdge = firstCycle.get(i);
            Edge secondEdge = secondEdgesByCube.get(firstEdge.getCubeId());
            if (secondEdge == null) {
                throw new IllegalStateException("Both cycles must contain an edge for every cube");
            }
            edgeFlips[i][0] = firstCycleFlips.get(firstEdge.getCubeId());
            edgeFlips[i][1] = secondCycleFlips.get(secondEdge.getCubeId());
        }

        int[][] solution = new int[firstCycle.size()][2];
        for (int i = 0; i < firstCycle.size(); i++) {
            Edge frontBackEdge = firstCycle.get(i);
            Edge leftRightEdge = secondEdgesByCube.get(frontBackEdge.getCubeId());
            int frontFace = edgeFlips[i][0] ? frontBackEdge.getToFace() : frontBackEdge.getFromFace();
            int leftFace = edgeFlips[i][1] ? leftRightEdge.getToFace() : leftRightEdge.getFromFace();

            solution[i][0] = INTERNAL_TO_INPUT_FACE[frontFace];
            solution[i][1] = rotationToPlaceLeftFace(frontFace, leftFace);
        }
        return solution;
    }

    private Map<String, Boolean> getCycleFlips(List<Edge> cycle) {
        if (cycle.size() != 4) {
            throw new IllegalStateException("Each cycle must contain four edges");
        }

        Map<String, Boolean> flipsByCube = new HashMap<>();
        Set<Edge> usedEdges = new HashSet<>();
        for (Edge firstEdge : cycle) {
            if (usedEdges.contains(firstEdge)) {
                continue;
            }

            usedEdges.add(firstEdge);
            flipsByCube.put(firstEdge.getCubeId(), false);
            String startColor = firstEdge.getFromColor();
            String currentColor = firstEdge.getToColor();

            while (!currentColor.equals(startColor)) {
                Edge nextEdge = null;
                boolean flipped = false;
                for (Edge candidate : cycle) {
                    if (usedEdges.contains(candidate)) {
                        continue;
                    }
                    if (candidate.getFromColor().equals(currentColor)) {
                        nextEdge = candidate;
                        break;
                    }
                    if (candidate.getToColor().equals(currentColor)) {
                        nextEdge = candidate;
                        flipped = true;
                        break;
                    }
                }
                if (nextEdge == null) {
                    throw new IllegalStateException("Cycle edges cannot be connected by matching colors");
                }

                usedEdges.add(nextEdge);
                flipsByCube.put(nextEdge.getCubeId(), flipped);
                currentColor = flipped ? nextEdge.getFromColor() : nextEdge.getToColor();
            }
        }
        return flipsByCube;
    }

    private int rotationToPlaceLeftFace(int frontFace, int leftFace) {
        int[] frontingRotation = switch (frontFace) {
            case 0 -> new int[] { 2, 1, 4, 3, 5, 0 };
            case 1 -> new int[] { 0, 2, 3, 5, 4, 1 };
            case 2 -> new int[] { 0, 1, 2, 3, 4, 5 };
            case 3 -> new int[] { 0, 5, 1, 2, 4, 3 };
            case 4 -> new int[] { 5, 1, 0, 3, 2, 4 };
            case 5 -> new int[] { 0, 3, 5, 1, 4, 2 };
            default -> throw new IllegalArgumentException("Face index must be between 0 and 5");
        };

        int face = frontingRotation[leftFace];
        for (int rotation = 0; rotation < 360; rotation += 90) {
            if (face == 1) {
                return rotation;
            }
            face = switch (face) {
                case 0 -> 3;
                case 3 -> 4;
                case 4 -> 1;
                case 1 -> 0;
                default -> face;
            };
        }
        throw new IllegalStateException("Cycle edges must use different opposite-face pairs");
    }


    public String printFacesList(){
        String faces = "";
        faces += "Cycle 1:\n";
        for (Edge edge : firstCycle) {
            faces += edge;
            faces += edge.cubeId;
            faces += "\n";
        }
        faces += "Cycle 2:\n";
        for (Edge edge : secondCycle) {
            faces += edge;
            faces += "\n";
        }

        return faces;

    }
}