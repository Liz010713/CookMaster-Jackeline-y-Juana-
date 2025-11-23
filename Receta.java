import java.util.ArrayList;
import java.util.List;

public class Receta {
    private String nombre;
    private String tiempoPreparacion;
    private List<Contenedora.Ingrediente> ingredientes;
    private List<Contenedora.Paso> pasos;
    private Contenedora.TipoReceta tipo;

    private Receta(RecetaBuilder builder) {
        this.nombre = builder.nombre;
        this.tiempoPreparacion = builder.tiempoPreparacion;
        this.ingredientes = builder.ingredientes;
        this.pasos = builder.pasos;
        this.tipo = builder.tipo;
    }

    String imprimirResumenRecetas() {
        throw new UnsupportedOperationException("Not supported yet.");
    }

    public static class RecetaBuilder {
        private String nombre;
        private String tiempoPreparacion;
        private List<Contenedora.Ingrediente> ingredientes = new ArrayList<>();
        private List<Contenedora.Paso> pasos = new ArrayList<>();
        private Contenedora.TipoReceta tipo;

        public RecetaBuilder setNombre(String nombre) {
            this.nombre = nombre;
            return this;
        }

        public RecetaBuilder setTiempo(String tiempo) {
            this.tiempoPreparacion = tiempo;
            return this;
        }

        public RecetaBuilder addIngrediente(String nombre, String cantidad) {
            ingredientes.add(new Contenedora.Ingrediente(nombre, cantidad));
            return this;
        }

        public RecetaBuilder addPaso(int num, String descripcion) {
            pasos.add(new Contenedora.Paso(num, descripcion));
            return this;
        }

        public RecetaBuilder setTipo(Contenedora.TipoReceta tipo) {
            this.tipo = tipo;
            return this;
        }

        public Receta build() {
            return new Receta(this);
        }
    }

    @Override
    public String toString() {
        return "\n--- " + nombre + " (" + tipo + ") ---\n" +
               "Tiempo: " + tiempoPreparacion + "\n" +
               "Ingredientes:\n" + ingredientes +
               "\nPasos:\n" + pasos;
    }

    public char[] imprimirDetalleRecetas() {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'imprimirDetalleRecetas'");
    }
}
