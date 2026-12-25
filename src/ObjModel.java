import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class ObjModel {
    private final List<Vector3> vertices = new ArrayList<>();
    private final List<Face> faces = new ArrayList<>();

    public void addVertex(Vector3 vertex) {
        vertices.add(vertex);
    }

    public void addFace(Face face) {
        faces.add(face);
    }

    public List<Vector3> getVertices() {
        return Collections.unmodifiableList(vertices);
    }

    public List<Face> getFaces() {
        return Collections.unmodifiableList(faces);
    }
}
