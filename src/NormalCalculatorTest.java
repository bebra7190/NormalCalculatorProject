import java.io.BufferedReader;
import java.io.IOException;
import java.io.StringReader;
import java.util.List;

public class NormalCalculatorTest {
    private static final String SQUARE = "v 0 0 0\nv 1 0 0\nv 1 1 0\nv 0 1 0\n";

    public static void main(String[] args) throws IOException {
        testFaces();
        testWeightedNormal();
        testDegenerateFace();
        testAlternativeAlgorithm();
        checkError("v x 0 0", "Некорректные координаты в строке 5");
        checkError("v 1 2", "Некорректная вершина в строке 5");
        checkError("f 1 2", "Грань содержит меньше трёх вершин в строке 5");
        checkError("f 1 2 x", "Некорректный индекс грани в строке 5");
        checkError("f 1 2 0", "Индекс вершины 0 недопустим (строка 5)");
        checkError("f 1 2 -5", "Индекс вершины вне диапазона (строка 5)");
        checkError("f 1 2 5", "Индекс вершины вне диапазона (строка 5)");
        System.out.println("Все тесты пройдены!");
    }

    private static ObjModel parse(String text) throws IOException {
        return ObjReader.parse(new BufferedReader(new StringReader(text)));
    }

    private static void testFaces() throws IOException {
        ObjModel model = parse(SQUARE + "# comment\n\nvn 0 0 1\nf 1 2 3\n"
                + "f -1/2 -2//1 -3/2/1 -4\nv 0 0 1");
        List<Vector3> normals = NormalCalculator.calculate(model);
        if (normals.size() != 2 || model.getVertices().size() != 5) {
            throw new AssertionError("Неверное количество граней или вершин");
        }
        checkVector(normals.get(0), 0, 0, 1);
        checkVector(normals.get(1), 0, 0, -1);
    }

    private static void testWeightedNormal() throws IOException {
        ObjModel model = parse("v 0 0 0\nv 2 0 0\nv 0 1 0\nv 0 0 1\nf 1 2 3 4");
        checkVector(NormalCalculator.calculate(model).get(0), 1 / Math.sqrt(5), 0, 2 / Math.sqrt(5));
    }

    private static void testDegenerateFace() throws IOException {
        try {
            NormalCalculator.calculate(parse(SQUARE + "f 1 2 1"));
            throw new AssertionError("Ожидалась ошибка для вырожденной грани");
        } catch (IllegalArgumentException ex) {
            if (!"Нельзя нормализовать нулевой вектор".equals(ex.getMessage())) {
                throw ex;
            }
        }
    }

    private static void testAlternativeAlgorithm() throws IOException {
        ObjModel model = parse(SQUARE + "f 1 2 3");
        List<Vector3> normals = NormalCalculator.calculate(model, NormalCalculatorTest::reverseNormal);
        checkVector(normals.get(0), 0, 0, -1);
    }

    private static Vector3 reverseNormal(Face face, List<Vector3> vertices) {
        return new Vector3(0, 0, 0).subtract(new FanNormalAlgorithm().calculate(face, vertices));
    }

    private static void checkVector(Vector3 actual, double x, double y, double z) {
        Vector3 expected = new Vector3(x, y, z);
        if (!(actual.subtract(expected).length() < 1e-9)) {
            throw new AssertionError("Ожидалось " + expected + ", получено " + actual);
        }
    }

    private static void checkError(String line, String expected) throws IOException {
        try {
            parse(SQUARE + line);
            throw new AssertionError("Ожидалась ошибка: " + expected);
        } catch (IOException ex) {
            if (!expected.equals(ex.getMessage())) {
                throw ex;
            }
        }
    }
}
