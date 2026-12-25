import java.util.List;

public class Main {
    public static void main(String[] args) {
        if (args.length < 1) {
            System.out.println("Использование: java Main <путь-к-файлу.obj>");
            return;
        }

        try {
            ObjModel model = ObjReader.read(args[0]);
            List<Vector3> normals = NormalCalculator.calculate(model);

            System.out.println("Вершин: " + model.getVertices().size());
            System.out.println("Граней: " + model.getFaces().size());

            for (int i = 0; i < normals.size(); i++) {
                System.out.println("Нормаль грани " + (i + 1) + ": " + normals.get(i));
            }
        } catch (Exception ex) {
            System.err.println("Ошибка: " + ex.getMessage());
        }
    }
}
