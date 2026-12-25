import java.util.List;

public final class FanNormalAlgorithm implements FaceNormalAlgorithm {
    @Override
    public Vector3 calculate(Face face, List<Vector3> vertices) {
        List<Integer> indices = face.getVertexIndices();
        Vector3 origin = vertices.get(indices.get(0));
        Vector3 previous = vertices.get(indices.get(1)).subtract(origin);
        Vector3 sum = new Vector3(0, 0, 0);

        // Длина векторного произведения задаёт вес треугольника по площади.
        for (int i = 2; i < indices.size(); i++) {
            Vector3 current = vertices.get(indices.get(i)).subtract(origin);
            sum = sum.add(previous.cross(current));
            previous = current;
        }
        return sum.normalize();
    }
}
