import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public final class ObjReader {
    private ObjReader() {
    }

    public static ObjModel read(String filePath) throws IOException {
        try (BufferedReader reader = new BufferedReader(new FileReader(filePath))) {
            return parse(reader);
        }
    }

    static ObjModel parse(BufferedReader reader) throws IOException {
        ObjModel model = new ObjModel();
        String line;
        int lineNumber = 0;
        while ((line = reader.readLine()) != null) {
            parseLine(model, line.trim(), ++lineNumber);
        }
        return model;
    }

    private static void parseLine(ObjModel model, String line, int number) throws IOException {
        if (line.isEmpty() || line.startsWith("#")) {
            return;
        }
        String[] parts = line.split("\\s+");
        switch (parts[0]) {
            case "v":
                model.addVertex(parseVertex(parts, number));
                break;
            case "f":
                model.addFace(parseFace(parts, number, model.getVertices().size()));
                break;
            default:
                // Неиспользуемые записи OBJ пропускаем.
                break;
        }
    }

    private static Vector3 parseVertex(String[] parts, int number) throws IOException {
        if (parts.length < 4) {
            throw new IOException("Некорректная вершина в строке " + number);
        }
        try {
            return new Vector3(Double.parseDouble(parts[1]),
                    Double.parseDouble(parts[2]), Double.parseDouble(parts[3]));
        } catch (NumberFormatException ex) {
            throw new IOException("Некорректные координаты в строке " + number, ex);
        }
    }

    private static Face parseFace(String[] parts, int number, int vertexCount) throws IOException {
        if (parts.length < 4) {
            throw new IOException("Грань содержит меньше трёх вершин в строке " + number);
        }
        List<Integer> indices = new ArrayList<>();
        for (int i = 1; i < parts.length; i++) {
            indices.add(parseIndex(parts[i], number, vertexCount));
        }
        return new Face(indices);
    }

    private static int parseIndex(String token, int number, int vertexCount) throws IOException {
        int index;
        try {
            index = Integer.parseInt(token.split("/", 2)[0]);
        } catch (NumberFormatException ex) {
            throw new IOException("Некорректный индекс грани в строке " + number, ex);
        }
        if (index == 0) {
            throw new IOException("Индекс вершины 0 недопустим (строка " + number + ")");
        }
        int position = index > 0 ? index - 1 : vertexCount + index;
        if (position < 0 || position >= vertexCount) {
            throw new IOException("Индекс вершины вне диапазона (строка " + number + ")");
        }
        return position;
    }
}
