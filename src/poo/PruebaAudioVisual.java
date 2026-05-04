package poo; 

import uni1a.*; 

public class PruebaAudioVisual {
    public static void main(String[] args) {
        System.out.println("Iniciando sistema de catálogo audiovisual...\n");

        // Creamos un arreglo con espacio para 5 contenidos
        ContenidoAudiovisual[] contenidos = new ContenidoAudiovisual[5];

        // 1. Prueba de Película y Actor (Relación de Agregación)
        Pelicula peli1 = new Pelicula("Avatar", 162, "Ciencia Ficción", "20th Century Fox");
        Actor actor1 = new Actor("Sam Worthington", 45);
        peli1.agregarActor(actor1);
        contenidos[0] = peli1;

        // 2. Prueba de SerieDeTV y Temporada (Relación de Composición)
        SerieDeTV serie1 = new SerieDeTV("Game of Thrones", 60, "Fantasía");
        serie1.agregarNuevaTemporada(1, 10);
        serie1.agregarNuevaTemporada(2, 10);
        contenidos[1] = serie1;

        // 3. Prueba de Documental e Investigador (Relación de Asociación)
        Documental doc1 = new Documental("Cosmos", 45, "Ciencia", "Astronomía");
        Investigador inv1 = new Investigador("Neil deGrasse Tyson", "Astrofísica");
        doc1.asignarInvestigador(inv1);
        contenidos[2] = doc1;

        // 4. Prueba de la nueva clase Anime 
        Anime anime1 = new Anime("Re:Zero", 24, "Isekai / Fantasía", "White Fox", false);
        anime1.agregarArco(1, 25);
        anime1.agregarArco(2, 25);
        contenidos[3] = anime1;

        // 5. Prueba de la nueva clase VideoStreaming
        VideoStreaming stream1 = new VideoStreaming("Final del Torneo", 150, "Esports", "Aleimoonfb", "Twitch", "Call of Duty: Warzone");
        contenidos[4] = stream1;

        // Bucle para mostrar los detalles de absolutamente todo
        for (ContenidoAudiovisual contenido : contenidos) {
            contenido.mostrarDetalles();
        }
        
        System.out.println("¡Prueba finalizada con éxito!");
    }
}