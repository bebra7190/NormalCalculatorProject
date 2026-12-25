import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public final class Face {
    private final List<Integer> vertexIndices;

    public Face(List<Integer> vertexIndices) {
        if (vertexIndices == null || vertexIndices.size() < 3) {
            throw new IllegalArgumentException("Грань должна содержать минимум 3 вершины");
        }
        this.vertexIndices = Collections.unmodifiableList(new ArrayList<>(vertexIndices));
    }

    public List<Integer> getVertexIndices() {
        return vertexIndices;
    }
}
