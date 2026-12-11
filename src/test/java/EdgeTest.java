import org.junit.jupiter.api.Test;

import com.example.Cube;
import com.example.Edge;

import static org.junit.jupiter.api.Assertions.*;

public class EdgeTest {
    @Test
    public void testConstructor(){

        //test entered fields
        Edge enteredFields = new Edge("C1E1","R","W","C1",0,4);
        assertEquals("C1E1", enteredFields.getEdgeId());
        assertEquals("R", enteredFields.getFromColor());
        assertEquals("W", enteredFields.getToColor());
        assertEquals("C1", enteredFields.getCubeId());
        assertEquals(0, enteredFields.getFromFace());
        assertEquals(4, enteredFields.getToFace());
        //test cube fields 

        //create cube and then use those fields to create an edge
        String[] validFaces = {"R","B","R","W","G","R"};
        Cube validCube = new Cube("C2",validFaces);
        Edge validEdge = new Edge("C2E2",validCube.getFace(1),validCube.getFace(3),validCube.getId(),1,3);
        assertEquals("C2E2", validEdge.getEdgeId());
        assertEquals("B", validEdge.getFromColor());
        assertEquals("W", validEdge.getToColor());
        assertEquals("C2", validEdge.getCubeId());
        assertEquals(1, validEdge.getFromFace());
        assertEquals(3, validEdge.getToFace());
    }

    @Test
    public void testExceptions(){
        //test exceptions
        //edge can only exist among opposite faces
        assertThrows(IllegalArgumentException.class, () -> {
            new Edge("C1E1","R","W","C1",0,3);
        });
        //7 is out of bounds for the faces, also not opposite to 4
        assertThrows(IllegalArgumentException.class, () -> {
            new Edge("C1E1","R","W","C1",7,4);
        });
    }

    @Test 
    public void testToString(){
        Edge toStringEdge = new Edge("C1E1","R","W","C1",0,4);
        String stringEdge = toStringEdge.toString();
        assertTrue(stringEdge.contains("Cube C1"));
        assertTrue(stringEdge.contains("R -> W"));

        String[] toStringFaces = {"R","B","R","W","G","R"};
        Cube toStringCube = new Cube("C2",toStringFaces);
        Edge secondToStringEdge = new Edge("C2E2",toStringCube.getFace(1),toStringCube.getFace(3),toStringCube.getId(),1,3);
        String secondStringEdge = secondToStringEdge.toString();
        assertTrue(secondStringEdge.contains("Cube C2"));
        assertTrue(secondStringEdge.contains("B -> W"));

    }
}
