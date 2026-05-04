package uni1a;

// Nueva subclase que hereda de ContenidoAudiovisual
public class VideoStreaming extends ContenidoAudiovisual {
    private String nombreStreamer;
    private String plataforma; 
    private String juegoJugado;

    public VideoStreaming(String titulo, int duracionEnMinutos, String genero, String nombreStreamer, String plataforma, String juegoJugado) {
        super(titulo, duracionEnMinutos, genero);
        this.nombreStreamer = nombreStreamer;
        this.plataforma = plataforma;
        this.juegoJugado = juegoJugado;
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Video de Streaming:");
        System.out.println("ID: " + getId());
        System.out.println("Título del Stream: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Categoría/Género: " + getGenero());
        System.out.println("Streamer: " + this.nombreStreamer);
        System.out.println("Plataforma: " + this.plataforma);
        System.out.println("Jugando a: " + this.juegoJugado);
        System.out.println();
    }
}