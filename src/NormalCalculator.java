import java.util.ArrayList;
import java.util.List;

public final class NormalCalculator {
    private NormalCalculator() {
    }

    public static List<Vector3> calculate(ObjModel model) {
        return calculate(model, new FanNormalAlgorithm());
    }

    public static List<Vector3> calculate(ObjModel model, FaceNormalAlgorithm algorithm) {
        List<Vector3> vertices = model.getVertices();
        List<Face> faces = model.getFaces();
        List<Vector3> normals = new ArrayList<>(faces.size());
        for (Face face : faces) {
            normals.add(algorithm.calculate(face, vertices));
        }
        return normals;
    }
}
