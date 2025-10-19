package jorgemorte.com.practicas; // Asegúrate que este paquete es el correcto

import androidx.appcompat.app.AppCompatActivity;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class JuegoActivity extends AppCompatActivity implements View.OnClickListener {

    // Vistas del Layout
    private TextView textViewPreguntaId;
    private TextView textViewPregunta;
    private TextView textViewVidas;
    private TextView textViewNivel;
    private Button btnOpcion1, btnOpcion2, btnOpcion3, btnOpcion4;
    private List<Button> listaBotones;

    // Lógica del juego
    private DBHelper dbHelper;
    private List<Pregunta> preguntasDelNivel;
    private Pregunta preguntaActual;
    private int indicePreguntaActual = 0;
    private int vidas = 3;
    private int nivelActual = 1;

    //guardar juego
    public static final String ESTADO_JUEGO_PREFS = "estado_juego_prefs";
    public static final String KEY_NIVEL = "nivelActual";
    public static final String KEY_INDICE_PREGUNTA = "indicePreguntaActual";
    public static final String KEY_VIDAS = "vidas";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_juego);

        // Inicializar las vistas
        textViewPreguntaId = findViewById(R.id.pregunta_id_textview);
        textViewPregunta = findViewById(R.id.pregunta);
        textViewVidas = findViewById(R.id.vidas_textview);
        textViewNivel = findViewById(R.id.nivel_textview);
        btnOpcion1 = findViewById(R.id.btnRespuesta1);
        btnOpcion2 = findViewById(R.id.btnRespuesta2);
        btnOpcion3 = findViewById(R.id.btnRespuesta3);
        btnOpcion4 = findViewById(R.id.btnRespuesta4);

        listaBotones = new ArrayList<>();
        listaBotones.add(btnOpcion1);
        listaBotones.add(btnOpcion2);
        listaBotones.add(btnOpcion3);
        listaBotones.add(btnOpcion4);

        for (Button btn : listaBotones) {
            btn.setOnClickListener(this);
        }

        dbHelper = new DBHelper(this);
        cargarEstado();
        iniciarNivel(nivelActual);
    }

    private void iniciarNivel(int nivel) {

        actualizarVidasUI();
        textViewNivel.setText("Nivel: " + nivel);

        preguntasDelNivel = dbHelper.getPreguntasAleatoriasPorNivel(nivel,8);


        if (preguntasDelNivel.isEmpty()) {
            textViewPregunta.setText("¡FELICIDADES, HAS COMPLETADO EL JUEGO!, otra vez????");
            for (Button btn : listaBotones) {
                btn.setVisibility(View.GONE);
            }
            new Handler().postDelayed(() -> iniciarNivel(1), 3000);
            return;
        }

        cargarSiguientePregunta();
    }

    private void cargarSiguientePregunta() {
        if (indicePreguntaActual < preguntasDelNivel.size()) {
            preguntaActual = preguntasDelNivel.get(indicePreguntaActual);

            textViewPreguntaId.setText("ID: " + preguntaActual.getId());
            textViewPregunta.setText(preguntaActual.getPregunta());

            List<String> opciones = preguntaActual.getOpcionesBarajadas();

            for (int i = 0; i < listaBotones.size(); i++) {
                Button btn = listaBotones.get(i);
                if (i < opciones.size() && opciones.get(i) != null) {
                    btn.setText(opciones.get(i));
                    btn.setVisibility(View.VISIBLE);
                    btn.setEnabled(true);
                } else {
                    btn.setVisibility(View.GONE);
                }
            }
        } else {
            Toast.makeText(this, "¡NIVEL " + nivelActual + " SUPERADO!", Toast.LENGTH_LONG).show();
            nivelActual++;
            vidas = 3;
            indicePreguntaActual = 0;
            new Handler().postDelayed(() -> iniciarNivel(nivelActual), 2000);
        }
    }

    @Override
    public void onClick(View v) {
        Button botonPulsado = (Button) v;
        String respuestaSeleccionada = botonPulsado.getText().toString();

        // Deshabilitar todos los botones para evitar múltiples clics
        for (Button btn : listaBotones) {
            btn.setEnabled(false);
        }

        if (respuestaSeleccionada.equals(preguntaActual.getCorrecta())) {
            botonPulsado.setBackgroundResource(R.color.verde);
            Toast.makeText(this, "¡Correcto!", Toast.LENGTH_SHORT).show();
            indicePreguntaActual++;
            new Handler().postDelayed(this::cargarSiguientePregunta, 1500);
        } else {
            botonPulsado.setBackgroundResource(R.color.rojo);
            vidas--;
            actualizarVidasUI();
            Toast.makeText(this, "Incorrecto...", Toast.LENGTH_SHORT).show();

            if (vidas <= 0) {
                Toast.makeText(this, "¡Has perdido! Reiniciando nivel...", Toast.LENGTH_LONG).show();
                vidas = 3;
                indicePreguntaActual = 0;
                new Handler().postDelayed(() -> iniciarNivel(nivelActual), 2000);
            } else {
                // Si aún quedan vidas, reactivar los botones después de un tiempo
                new Handler().postDelayed(() -> {
                    for (Button btn : listaBotones) {
                        btn.setEnabled(true);
                    }
                }, 1500);
            }
        }
    }

    private void actualizarVidasUI() {
        textViewVidas.setText("" + vidas);
    }

    protected void onPause(){ // abres de que el juego pase a segundo plano
        super.onPause();
        guardarEstadoJuego();
    }
    private void guardarEstadoJuego(){
        //acceso al archivo de preferencias
        SharedPreferences sharedPreferences = getSharedPreferences(ESTADO_JUEGO_PREFS, MODE_PRIVATE); // modo private es para que solo mi app aceda
        //hacemos un editor para modificar el archivo
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putInt(KEY_NIVEL, nivelActual);
        editor.putInt(KEY_INDICE_PREGUNTA, indicePreguntaActual);
        editor.putInt(KEY_VIDAS, vidas);
        //aplicamos cambio
        editor.apply();
    }
    private void cargarEstado(){
        SharedPreferences sharedPreferences = getSharedPreferences(ESTADO_JUEGO_PREFS, MODE_PRIVATE);
        //valor por defectos por si no existe
        nivelActual = sharedPreferences.getInt(KEY_NIVEL, 1);
        indicePreguntaActual = sharedPreferences.getInt(KEY_INDICE_PREGUNTA, 0);
        vidas = sharedPreferences.getInt(KEY_VIDAS, 3);
    }
}