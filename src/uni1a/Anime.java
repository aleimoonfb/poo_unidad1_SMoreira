package uni1a;

import java.util.ArrayList;
import java.util.List;

// Nueva subclase que hereda de ContenidoAudiovisual
public class Anime extends ContenidoAudiovisual {
    private String estudioAnimacion;
    private boolean enEmision;
    
    // Reutilizamos la clase existente Temporada para crear una relación
    private List<Temporada> arcos;

    public Anime(String titulo, int duracionEnMinutos, String genero, String estudioAnimacion, boolean enEmision) {
        super(titulo, duracionEnMinutos, genero);
        this.estudioAnimacion = estudioAnimacion;
        this.enEmision = enEmision;
        this.arcos = new ArrayList<>();
    }

    // Método para relacionar el anime con sus temporadas
    public void agregarArco(int numeroTemporada, int cantidadEpisodios) {
        Temporada nuevoArco = new Temporada(numeroTemporada, cantidadEpisodios);
        this.arcos.add(nuevoArco);
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Anime:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración por episodio: " + getDuracionEnMinutos() + " min");
        System.out.println("Género: " + getGenero());
        System.out.println("Estudio de Animación: " + this.estudioAnimacion);
        System.out.println("Estado: " + (this.enEmision ? "En Emisión" : "Finalizado"));
        
        if(!arcos.isEmpty()) {
            System.out.println("Temporadas/Arcos:");
            for(Temporada arco : arcos) {
                System.out.println(" - Arco " + arco.getNumeroTemporada() + " (" + arco.getCantidadEpisodios() + " episodios)");
            }
        }
        System.out.println();
    }
}