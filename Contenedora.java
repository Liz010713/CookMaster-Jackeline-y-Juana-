
public class Contenedora{

    public enum TipoReceta {
        POSTRE,
        PLATO_FUERTE,
        BEBIDA
    }
    static public class Ingrediente {
        private String nombre;
        private String cantidad;

        public Ingrediente(String nombre, String cantidad) {
            this.nombre = nombre;
            this.cantidad = cantidad;
        }

        @Override
        public String toString() {
            return cantidad + " de " + nombre;
        }

        public String getNombre() {
            return nombre;
        }

        public String getCantidad() {
            return cantidad;
        }
    }
    static public class Paso {
        private int numero;
        private String descripcion;

        public Paso(int numero, String descripcion) {
            this.numero = numero;
            this.descripcion = descripcion;
        }

        @Override
        public String toString() {
            return numero + ") " + descripcion;
        }
    }

}