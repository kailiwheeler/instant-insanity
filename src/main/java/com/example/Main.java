package com.example;

public class Main {
    public static void main(String[] args) {
        String[][] faces = {
            { "R" }, { "R" }, { "R" }, { "R" }, { "R" }, { "R" },
            { "W" }, { "W" }, { "W" }, { "W" }, { "W" }, { "W" },
            { "B" }, { "B" }, { "B" }, { "B" }, { "B" }, { "B" },
            { "G" }, { "G" }, { "G" }, { "G" }, { "G" }, { "G" }, };
        String[][] faceSwitch = {
            { "front1" }, { "back1" }, { "right1" }, { "left1" }, { "top1" }, { "bottom1" },
            { "front2" }, { "back2" }, { "right2" }, { "left2" }, { "top2" }, { "bottom2" },
            { "front3" }, { "back3" }, { "right3" }, { "left3" }, { "top3" }, { "bottom3" },
            { "front4" }, { "back4" }, { "right4" }, { "left4" }, { "top4" }, { "bottom4" },
        };

        for (String[] row : faceSwitch) {
            for (String name : row) {
                System.out.print(name + " ");
            }
            System.out.println(); // New line after each inner array
        }

        String[][] newFaces = Solver.getFaces(faceSwitch);

        for (String[] row : newFaces) {
            for (String name : row) {
                System.out.print(name + " ");
            }
            System.out.println(); // New line after each inner array
        }

        System.out.print(Solver.getSolution(faces).toString());
    }
}