/**
 * Class Pelicula
 */
package uni1a;

import java.util.ArrayList;
import java.util.List;

// Subclase Pelicula que extiende de ContenidoAudiovisual
public class Pelicula extends ContenidoAudiovisual {
    private String estudio;
    
    // Relación de Agregación: La película agrupa actores, pero los actores existen por su cuenta.
    private List<Actor> actores;

    public Pelicula(String titulo, int duracionEnMinutos, String genero, String estudio) {
        super(titulo, duracionEnMinutos, genero);
        this.estudio = estudio;
        this.actores = new ArrayList<>(); // Inicializamos la lista de actores
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String estudio) {
        this.estudio = estudio;
    }
    
    // Método para agregar un actor a la lista
    public void agregarActor(Actor actor) {
        this.actores.add(actor);
    }
    
    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la película:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Estudio: " + estudio);
        
        // Añadimos un pequeño bucle para mostrar los actores si es que hay alguno
        if(!actores.isEmpty()) {
            System.out.println("Actores en la película:");
            for(Actor actor : actores) {
                System.out.println(" - " + actor.getNombre() + " (Edad: " + actor.getEdad() + ")");
            }
        }
        System.out.println();
    }
}