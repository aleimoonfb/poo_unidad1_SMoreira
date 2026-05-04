/**
 * Class SerieDeTV
 */
package uni1a;

import java.util.ArrayList;
import java.util.List;

// Subclase SerieDeTV que extiende de ContenidoAudiovisual
public class SerieDeTV extends ContenidoAudiovisual {
    // Relación de Composición: Las temporadas pertenecen exclusivamente a esta serie.
    private List<Temporada> temporadasList;

    public SerieDeTV(String titulo, int duracionEnMinutos, String genero) {
        super(titulo, duracionEnMinutos, genero);
        this.temporadasList = new ArrayList<>();
    }

    // Método que demuestra la composición: La SerieDeTV es la única encargada de "crear" sus temporadas
    public void agregarNuevaTemporada(int numeroTemporada, int cantidadEpisodios) {
        Temporada nuevaTemporada = new Temporada(numeroTemporada, cantidadEpisodios);
        this.temporadasList.add(nuevaTemporada);
    }
    
    @Override
    public void mostrarDetalles() {
        
        System.out.println("Detalles de la Serie de TV:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos (promedio): " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Cantidad de Temporadas: " + this.temporadasList.size());
        
        // Bucle para mostrar las temporadas creadas
        if(!temporadasList.isEmpty()) {
            for(Temporada temp : temporadasList) {
                System.out.println(" - Temporada " + temp.getNumeroTemporada() + " (" + temp.getCantidadEpisodios() + " episodios)");
            }
        }
        System.out.println();
    }
}