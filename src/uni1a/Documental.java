/**
 * Class Documental
 */
package uni1a;

// Subclase Documental que extiende de ContenidoAudiovisual
public class Documental extends ContenidoAudiovisual {
    private String tema;
    
    // Relación de Asociación: Un documental puede tener un investigador principal asociado
    private Investigador investigadorPrincipal;

    public Documental(String titulo, int duracionEnMinutos, String genero, String tema) {
        super(titulo, duracionEnMinutos, genero);
        this.tema = tema;
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String tema) {
        this.tema = tema;
    }
    
    // Método para asociar un investigador al documental
    public void asignarInvestigador(Investigador investigador) {
        this.investigadorPrincipal = investigador;
    }
    
    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles del Documental:"); // Texto corregido
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración en minutos: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Tema: " + this.tema);
        
        // Verificamos si hay un investigador asignado antes de imprimir
        if (investigadorPrincipal != null) {
            System.out.println("Investigador Principal: " + investigadorPrincipal.getNombre() + " (Especialidad: " + investigadorPrincipal.getEspecialidad() + ")");
        } else {
            System.out.println("Investigador Principal: Ninguno asignado aún.");
        }
        System.out.println();
    }
}