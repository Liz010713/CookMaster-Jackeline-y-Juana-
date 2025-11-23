import java.util.ArrayList;
import java.util.List;

public class LibroRecetas {

    private static LibroRecetas instancia;
    private List<Receta> recetas = new ArrayList<>();

    private LibroRecetas() {}

    public static LibroRecetas getInstancia() {
        if (instancia == null) {
            instancia = new LibroRecetas();
        }
        return instancia;
    }

    public void agregarReceta(Receta r) {
        recetas.add(r);
    }

    public List<Receta> listarRecetas() {
        return recetas;
    }

    public Receta buscarPorNombre(String nombre) {
        return recetas.stream()
                .filter(r -> r.toString().contains(nombre))
                .findFirst()
                .orElse(null);
    }
}
