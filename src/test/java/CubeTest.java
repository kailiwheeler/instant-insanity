import org.junit.jupiter.api.Test;

import com.example.Cube;
import com.example.Edge;

import static org.junit.jupiter.api.Assertions.*;
import java.util.List;

public class CubeTest {
    @Test
    public void testConstructor() {
        //test valid constructor 
        String[] validFaces = {"R","G","B","W","R","G"};
        Cube validCube = new Cube("C1", validFaces);

        assertEquals("C1", validCube.getId());

        assertArrayEquals(validFaces, validCube.getFaces());
        assertEquals("R", validCube.getFace(0));
        assertEquals("W", validCube.getFace(3));
    }
    @Test
    public void testExceptions() {

        //test invalid length of faces
        String[] invalidFaces = {"R","G","B"}; 
        assertThrows(IllegalArgumentException.class, () -> {
            new Cube("C2", invalidFaces);
        });

        //test invalid face colors
        String[] invalidColors = {"R","G","B","W","Y","O"};
        assertThrows(IllegalArgumentException.class, () -> {
            new Cube("C3", invalidColors);
        });
    }

    @Test
    public void testOppositePairs() {
        //test that the opposite pairs follow {0,4},{1,3},{2,5} form
        Cube oppCube = new Cube("C4", new String[]{"R","G","B","W","R","G"});
        int[][] ops = oppCube.getOppositePairs();

        assertEquals(3, ops.length);
        assertArrayEquals(new int[]{0,4}, ops[0]);
        assertArrayEquals(new int[]{1,3}, ops[1]);
        assertArrayEquals(new int[]{2,5}, ops[2]);
    }

    @Test
    public void testEdgesCreatedAutomatically() {
        //test makeEdges() called in constuctor of Cube
        String[] faces = {"R","B","G","W","R","G"};
        Cube testCube = new Cube("C2", faces);

        List<Edge> edges = testCube.getEdges();
        assertEquals(3, edges.size());

        Edge e0 = edges.get(0);
        assertEquals("C2E0", e0.getEdgeId());
        assertEquals("R", e0.getFromColor());
        assertEquals("R", e0.getToColor());
        assertEquals("C2", e0.getCubeId());
        assertEquals(0, e0.getFromFace());
        assertEquals(4, e0.getToFace());

        Edge e1 = edges.get(1);
        assertEquals("C2E1", e1.getEdgeId());
        assertEquals("B", e1.getFromColor());
        assertEquals("W", e1.getToColor());
        assertEquals("C2", e1.getCubeId());
        assertEquals(1, e1.getFromFace());
        assertEquals(3, e1.getToFace());

        Edge e2 = edges.get(2);
        assertEquals("C2E2", e2.getEdgeId());
        assertEquals("G", e2.getFromColor());
        assertEquals("G", e2.getToColor());
        assertEquals("C2", e2.getCubeId());
        assertEquals(2, e2.getFromFace());
        assertEquals(5, e2.getToFace());
    }

    @Test
    public void testEdgesAreIndependentObjects() {
        //test that each edge is differerent
        String[] faces = {"R","G","B","W","R","G"};
        Cube testCube = new Cube("C3", faces);

        List<Edge> edges = testCube.getEdges();
        assertNotSame(edges.get(0), edges.get(1));
        assertNotSame(edges.get(1), edges.get(2));
    }
}

