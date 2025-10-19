package jorgemorte.com.practicas;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/**
 * Clase modelo para representar una pregunta del juego.
 */
public class Pregunta {
    private int id;
    private String pregunta;
    private String correcta;
    private List<String> opciones;

    public Pregunta(int id, String pregunta, String correcta, List<String> opciones) {
        this.id = id;
        this.pregunta = pregunta;
        this.correcta = correcta;
        this.opciones = opciones;
    }

    // Getters
    public int getId() {
        return id;
    }

    public String getPregunta() {
        return pregunta;
    }

    public String getCorrecta() {
        return correcta;
    }

    /**
     * Devuelve la lista de opciones después de barajarlas.
     * También elimina las opciones nulas o vacías.
     * @return Una lista de opciones barajadas.
     */
    public List<String> getOpcionesBarajadas() {
        List<String> opcionesBarajadas = new ArrayList<>();
        // Filtrar opciones nulas o vacías antes de barajar
        for (String opcion : this.opciones) {
            if (opcion != null && !opcion.trim().isEmpty()) {
                opcionesBarajadas.add(opcion);
            }
        }
        Collections.shuffle(opcionesBarajadas);
        return opcionesBarajadas;
    }

    // Setters (opcionales, si los necesitas)
    public void setId(int id) {
        this.id = id;
    }

    public void setPregunta(String pregunta) {
        this.pregunta = pregunta;
    }

    public void setCorrecta(String correcta) {
        this.correcta = correcta;
    }

    public void setOpciones(List<String> opciones) {
        this.opciones = opciones;
    }
}