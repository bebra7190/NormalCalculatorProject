import java.util.List;

public interface FaceNormalAlgorithm {
    Vector3 calculate(Face face, List<Vector3> vertices);
}
