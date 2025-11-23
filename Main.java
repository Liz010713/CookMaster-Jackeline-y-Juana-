public class Main {
        public static void main(String[] args) {

                LibroRecetas libro = LibroRecetas.getInstancia();

                // -------------------- QUESILLO --------------------
                Receta quesillo = new Receta.RecetaBuilder()
                                .setNombre("Quesillo")
                                .setTiempo("1 hora")
                                .setTipo(Contenedora.TipoReceta.POSTRE)
                                .addIngrediente("Leche Entera", "360 ml")
                                .addIngrediente("Leche Condensada", "360 g")
                                .addIngrediente("Huevos", "5 unidades")
                                .addIngrediente("Ron", "Cantidad necesaria")
                                .addIngrediente("Vainilla", "Cantidad necesaria")
                                .addIngrediente("Azúcar Tradicional", "300 g")
                                .addPaso(1, "Preparar el azúcar en el molde para formar el melado.")
                                .addPaso(2, "Licuar el resto de los ingredientes.")
                                .addPaso(3, "Colocar la mezcla en el molde y cocinar en baño María por 1 hora.")
                                .build();

                libro.agregarReceta(quesillo);

                // -------------------- ARROZ CON POLLO --------------------
                Receta arrozPollo = new Receta.RecetaBuilder()
                                .setNombre("Arroz con Pollo")
                                .setTiempo("1 hora")
                                .setTipo(Contenedora.TipoReceta.PLATO_FUERTE)
                                .addIngrediente("Mix de Verduras", "300 g")
                                .addIngrediente("Pechuga Mechada", "1000 g")
                                .addIngrediente("Salchicha Ranchera", "Cantidad necesaria")
                                .addIngrediente("Arroz", "2 tazas")
                                .addIngrediente("Caldo de Pollo", "4 tazas")
                                .addIngrediente("Aceite", "Cantidad necesaria")
                                .addIngrediente("Sal", "Cantidad necesaria")
                                .addPaso(1, "Sofreír el mix de verduras con aceite.")
                                .addPaso(2, "Añadir la pechuga mechada y sofreír.")
                                .addPaso(3, "Agregar el arroz y sofreírlo.")
                                .addPaso(4, "Añadir el caldo de pollo y ajustar sal.")
                                .addPaso(5, "Tapar y cocinar por 30 minutos.")
                                .build();

                libro.agregarReceta(arrozPollo);

                // -------------------- AGUAPANELA CON LIMÓN --------------------
                Receta aguapanela = new Receta.RecetaBuilder()
                                .setNombre("Aguapanela con Limón")
                                .setTiempo("10 min")
                                .setTipo(Contenedora.TipoReceta.BEBIDA)
                                .addIngrediente("Agua", "1 litro")
                                .addIngrediente("Panela", "400 g")
                                .addIngrediente("Limón", "Cantidad necesaria")
                                .addPaso(1, "Llevar la panela al fuego para obtener el dulzor.")
                                .addPaso(2, "Obtener el jugo de los limones.")
                                .addPaso(3, "Mezclar en una jarra el agua con el jugo.")
                                .addPaso(4, "Ajustar sabor y servir.")
                                .build();

                libro.agregarReceta(aguapanela);

                // MOSTRAR RECETAS
                libro.listarRecetas().forEach(System.out::println);

                
        }
}
