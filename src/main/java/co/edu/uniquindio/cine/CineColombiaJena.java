package co.edu.uniquindio.cine;

import org.apache.jena.query.*;
import org.apache.jena.rdf.model.*;
import org.apache.jena.vocabulary.RDF;
import java.io.StringWriter;

public class CineColombiaJena {

    // Definición del namespace base para la ontología
    private static final String URI_BASE = "http://www.cinecolombia.com/ontologia#";

    public static void main(String[] args) {
        // 1. Inicialización del Modelo
        // Se utiliza createDefaultModel para manejar los grafos RDF en memoria
        Model model = ModelFactory.createDefaultModel();
        model.setNsPrefix("cine", URI_BASE);

        // 2. Definición de Propiedades (Predicados)
        Property dirigidaPor = model.createProperty(URI_BASE, "dirigidaPor");
        Property tieneGenero = model.createProperty(URI_BASE, "tieneGenero");
        Property duracionMin = model.createProperty(URI_BASE, "duracionMinutos");
        Property proyectadaEn = model.createProperty(URI_BASE, "proyectadaEn");
        Property tieneActor = model.createProperty(URI_BASE, "tieneActor");

        // 3. Creación de Recursos (Sujetos y Objetos)
        // Cine
        Resource portalQuindio = model.createResource(URI_BASE + "CineColombia_PortalQuindio");

        // Película 1: El diablo viste a la moda 2
        Resource diablo = model.createResource(URI_BASE + "El_Diablo_Viste_A_La_Moda_2")
                .addProperty(RDF.type, "Pelicula")
                .addProperty(dirigidaPor, "David Frankel")
                .addProperty(tieneGenero, "Comedia")
                .addProperty(tieneGenero, "Drama")
                .addProperty(duracionMin, model.createTypedLiteral(120))
                .addProperty(tieneActor, "Stanley Tucci")
                .addProperty(tieneActor, "Anne Hathaway")
                .addProperty(tieneActor, "Meryl Streep")
                .addProperty(proyectadaEn, portalQuindio);

        // Película 2: Miachel
        Resource miachel = model.createResource(URI_BASE + "Miachel")
                .addProperty(RDF.type, "Pelicula")
                .addProperty(dirigidaPor, "Antoine Fuqua")
                .addProperty(tieneGenero, "Drama")
                .addProperty(tieneGenero, "Biografia")
                .addProperty(tieneGenero, "Historia")
                .addProperty(duracionMin, model.createTypedLiteral(127))
                .addProperty(tieneActor, "Jaafar Jackson")
                .addProperty(tieneActor, "Colman Domingo")
                .addProperty(proyectadaEn, portalQuindio);

        // Película 3: El pasajero del diablo
        Resource pasajero = model.createResource(URI_BASE + "El_Pasajero_Del_Diablo")
                .addProperty(RDF.type, "Pelicula")
                .addProperty(dirigidaPor, "André Øvredal")
                .addProperty(tieneGenero, "Terror")
                .addProperty(duracionMin, model.createTypedLiteral(94))
                .addProperty(tieneActor, "Melissa Leo")
                .addProperty(tieneActor, " Lou Llobell")
                .addProperty(proyectadaEn, portalQuindio);


        // Película 4: THe sheep detectives
        Resource theSheepDetectives = model.createResource(URI_BASE + "Las_Ovejas_Detectives")
                .addProperty(RDF.type, "Pelicula")
                .addProperty(dirigidaPor, "Kyle Balda")
                .addProperty(tieneGenero, "Animacion")
                .addProperty(tieneGenero, "Comedia")
                .addProperty(duracionMin, model.createTypedLiteral(11))
                .addProperty(tieneActor, "Hugh Jackman")
                .addProperty(tieneActor, "Bryan Cranston")
                .addProperty(proyectadaEn, portalQuindio);

        // Película 5:super mario galaxy
        Resource superMarioGalaxy = model.createResource(URI_BASE + "Super_Mario_Galaxy")
                .addProperty(RDF.type, "Pelicula")
                .addProperty(dirigidaPor, "Aaron Horvath")
                .addProperty(dirigidaPor, "Michael Jelenic")
                .addProperty(tieneGenero, "Animacion")
                .addProperty(tieneGenero, "Comedia")
                .addProperty(duracionMin, model.createTypedLiteral(98))
                .addProperty(tieneActor, "Jack Black")
                .addProperty(tieneActor, "Chris Pratt")
                .addProperty(proyectadaEn, portalQuindio);


        // 4. Salida en formato RDF/XML
        System.out.println("=== ESTRUCTURA RDF/XML GENERADA ===");
        StringWriter out = new StringWriter();
        // El método write toma el modelo y lo serializa explícitamente en "RDF/XML-ABBREV"
        model.write(out, "RDF/XML-ABBREV");
        System.out.println(out.toString());

        // 5. Ejecución de Consultas SPARQL
        ejecutarConsultasSPARQL(model);
    }

    private static void ejecutarConsultasSPARQL(Model model) {
        System.out.println("\n=== RESULTADOS DE CONSULTAS SPARQL ===");

        // Arreglo con las 10 consultas exigidas, diseñadas para explorar diferentes facetas del RDF
        String[] consultas = {
                // 1. Listar todas las películas
                "SELECT ?pelicula WHERE { ?pelicula a 'Pelicula' }",

                // 2. Obtener los directores de cada película
                "PREFIX cine: <" + URI_BASE + "> " +
                        "SELECT ?pelicula ?director WHERE { ?pelicula cine:dirigidaPor ?director }",

                // 3. Películas de un género específico (Ciencia Ficcion)
                "PREFIX cine: <" + URI_BASE + "> " +
                        "SELECT ?pelicula WHERE { ?pelicula cine:tieneGenero 'Ciencia Ficcion' }",

                // 4. Actores de Super mario galaxy
                "PREFIX cine: <" + URI_BASE + "> " +
                        "SELECT ?actor WHERE { cine:Super_Mario_Galaxy cine:tieneActor ?actor }",

                // 5. Películas con duración mayor a 120 minutos
                "PREFIX cine: <" + URI_BASE + "> " +
                        "SELECT ?pelicula ?duracion WHERE { ?pelicula cine:duracionMinutos ?duracion . FILTER(?duracion > 120) }",

                // 6. Contar cuántas películas hay por género
                "PREFIX cine: <" + URI_BASE + "> " +
                        "SELECT ?genero (COUNT(?pelicula) AS ?total) WHERE { ?pelicula cine:tieneGenero ?genero } GROUP BY ?genero",

                // 7. Dónde se proyecta super mario
                "PREFIX cine: <" + URI_BASE + "> " +
                        "SELECT ?cine WHERE { cine:Super_Mario_Galaxy cine:proyectadaEn ?cine }",

                // 8. Películas con duración exacta de 94 minutos
                "PREFIX cine: <" + URI_BASE + "> " +
                        "SELECT ?pelicula WHERE { ?pelicula cine:duracionMinutos 94 }",

                // 9. Listar películas y sus géneros ordenados alfabéticamente por el género
                "PREFIX cine: <" + URI_BASE + "> " +
                        "SELECT ?pelicula ?genero WHERE { ?pelicula cine:tieneGenero ?genero } ORDER BY ?genero",

                // 10. Consultar si Jack Black actúa en alguna película y mostrar cuál
                "PREFIX cine: <" + URI_BASE + "> " +
                        "SELECT ?pelicula WHERE { ?pelicula cine:tieneActor 'Jack Black' }"
        };

        // Iterador para ejecutar y procesar cada consulta
        for (int i = 0; i < consultas.length; i++) {
            System.out.println("\nConsulta " + (i + 1) + ":");
            Query query = QueryFactory.create(consultas[i]);

            try (QueryExecution qexec = QueryExecutionFactory.create(query, model)) {
                ResultSet results = qexec.execSelect();
                ResultSetFormatter.out(System.out, results, query);
            }
        }
    }
}