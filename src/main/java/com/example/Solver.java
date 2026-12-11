package com.example;

import java.util.*;

public class Solver {

    public static final String[] COLORS = { "R", "G", "B", "W" };

    public static int[][] getSolution(String[][] sides) {
        Solution solution = solve(createCubes(sides));
        if (solution == null) {
            return null;
        } else {
            return solution.getFacesOrdered();
        }
    }

    private static Cube[] createCubes(String[][] sides) {
        String[][] cubeFaces = getFaces(sides);
        Cube[] cubes = new Cube[4];
        for (int i = 0; i < 4; i++) {
            cubes[i] = new Cube(String.valueOf(i + 1), cubeFaces[i]);
        }
        return cubes;
    }

    public static String[][] getFaces(String[][] sides) {
        int len = sides.length;
        // convert from the form [['R'],['W'],['R'],...,['B']] to
        // [['R','W',...,'R'],['R','W',...,'R'],['R','W',...,'R'],['R','W',...,'R']]
        String[][] cubeFaces = {
                { "X", "X", "X", "X", "X", "X" },
                { "X", "X", "X", "X", "X", "X" },
                { "X", "X", "X", "X", "X", "X" },
                { "X", "X", "X", "X", "X", "X" }
        };
        for (int i = 0; i < len; i++) {
            int row = i / 6;
            int col = i % 6;
            cubeFaces[row][col] = sides[i][0];
        }
        // convert from [front, back, right, left, top, bottom] to [0, 1, 2, 3, 4, 5]
        // (matching the original lables of the cube)
        String[][] newCubeFaces = {
                { "X", "X", "X", "X", "X", "X" },
                { "X", "X", "X", "X", "X", "X" },
                { "X", "X", "X", "X", "X", "X" },
                { "X", "X", "X", "X", "X", "X" }
        };
        for (int row = 0; row < 4; row++) {
            for (int col = 0; col < 6; col++) {
                if (col == 0) {
                    newCubeFaces[row][col] = cubeFaces[row][4];
                }
                if (col == 1) {
                    newCubeFaces[row][col] = cubeFaces[row][3];
                }
                if (col == 2) {
                    newCubeFaces[row][col] = cubeFaces[row][0];
                }
                if (col == 3) {
                    newCubeFaces[row][col] = cubeFaces[row][2];
                }
                if (col == 4) {
                    newCubeFaces[row][col] = cubeFaces[row][5];
                }
                if (col == 5) {
                    newCubeFaces[row][col] = cubeFaces[row][1];
                }
            }
        }
        return newCubeFaces;
    }

    public static Solution solve(Cube[] cubes) {
        return findFirstCycle(cubes, 0, new ArrayList<>());
    }

    public static Solution findFirstCycle(Cube[] cubes, int cubeIndex, List<Edge> firstCycle) {
        if (cubeIndex == cubes.length) {
            if (!isCycle(firstCycle)) {
                return null;
            }
            List<Edge> secondCycle = new ArrayList<>();
            if (findSecondCycle(cubes, 0, firstCycle, secondCycle)) {
                // System.out.println(firstCycle);
                // System.out.println(secondCycle);
                return new Solution(new ArrayList<>(firstCycle), new ArrayList<>(secondCycle));
            }

            return null;
        }

        for (Edge edge : cubes[cubeIndex].getEdges()) {
            firstCycle.add(edge);

            Solution solution = findFirstCycle(cubes, cubeIndex + 1, firstCycle);

            if (solution != null) {
                return solution;
            }

            firstCycle.remove(firstCycle.size() - 1);
        }

        return null;
    }

    public static boolean findSecondCycle(Cube[] cubes, int cubeIndex, List<Edge> firstCycle, List<Edge> secondCycle) {
        if (cubeIndex == cubes.length) {
            // System.out.println(firstCycle);
            if (!isCycle(secondCycle)) {
                return false;
            }
            return true;
        }
        List<Edge> usedEdges = firstCycle;
        for (Edge edge : cubes[cubeIndex].getEdges()) {
            if (usedEdges.contains(edge)) {
                continue;
            }
            secondCycle.add(edge);
            if (findSecondCycle(cubes, cubeIndex + 1, firstCycle, secondCycle)) {
                return true;
            }
            secondCycle.remove(secondCycle.size() - 1);
        }
        return false;
    }

    public static boolean isCycle(List<Edge> edges) {
        if (edges.size() != 4) {
            return false;
        }
        Map<String, Integer> degree = new HashMap<>();
        for (String color : COLORS) {
            degree.put(color, 0);
        }
        for (Edge edge : edges) {
            degree.put(edge.getFromColor(), degree.get(edge.getFromColor()) + 1);
            degree.put(edge.getToColor(), degree.get(edge.getToColor()) + 1);
        }
        for (String color : COLORS) {
            if (degree.get(color) != 2) {
                return false;
            }
        }
        return true;
    }

}
