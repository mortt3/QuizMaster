package jorgemorte.com.practicas;

import android.content.ContentValues;
import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.database.Cursor;
import android.util.Log;

import java.util.ArrayList;
import java.util.List;



public class DBHelper extends SQLiteOpenHelper{
    private static final String DB_NAME = "preguntas.db";
    // IMPORTANTE: Versión final para la actualización masiva.
    private static final int DB_VERSION = 8;

    // Constantes de la tabla
    private static final String TABLE_PREGUNTAS = "preguntas";
    private static final String KEY_ID = "id";
    private static final String KEY_NIVEL = "nivel";
    private static final String KEY_PREGUNTA = "pregunta";
    private static final String KEY_CORRECTA = "correcta";
    private static final String KEY_OPCION1 = "opcion1";
    private static final String KEY_OPCION2 = "opcion2";
    private static final String KEY_OPCION3 = "opcion3";
    private static final String KEY_OPCION4 = "opcion4";


    public DBHelper(Context context) {
        super(context, DB_NAME, null, DB_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        String CREATE_PREGUNTAS_TABLE = "CREATE TABLE " + TABLE_PREGUNTAS + "("
                + KEY_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
                + KEY_NIVEL + " INTEGER,"
                + KEY_PREGUNTA + " TEXT,"
                + KEY_CORRECTA + " TEXT,"
                + KEY_OPCION1 + " TEXT,"
                + KEY_OPCION2 + " TEXT,"
                + KEY_OPCION3 + " TEXT,"
                + KEY_OPCION4 + " TEXT" + ")";
        db.execSQL(CREATE_PREGUNTAS_TABLE);

        insertarPreguntasIniciales(db);
    }
    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_PREGUNTAS);
        onCreate(db);
    }


    private void insertarPreguntasIniciales(SQLiteDatabase db) {
        // NIVEL 1!!!
        addPregunta(db, 1, "¿Qué tiene un ojo pero no puede ver?", "Una aguja", "Un cíclope", "Una aguja", "Una tormenta", "Un río");
        addPregunta(db, 1, "Tiene ciudades, pero no casas. Tiene montañas, pero no árboles. Tiene agua, pero no peces. ¿Qué es?", "Un mapa", "Un sueño", "Un libro de geografía", "La imaginación", "Un mapa");
        addPregunta(db, 1, "Si me tienes, quieres compartirme. Si me compartes, no me tienes. ¿Qué soy?", "Un secreto", "Dinero", "Un chiste", "Un secreto", "Felicidad");
        addPregunta(db, 1, "¿Qué es tan frágil que decir su nombre lo rompe?", "El silencio", "Un cristal", "Una promesa", "Un susurro", "El silencio");
        addPregunta(db, 1, "Siempre estoy delante de ti, pero nunca me puedes ver. ¿Qué soy?", "El futuro", "El aire", "El futuro", "Tus gafas", "El horizonte");
        addPregunta(db, 1, "¿Qué sube pero nunca baja?", "Tu edad", "El humo", "La temperatura", "Tu edad", "Una burbuja");
        addPregunta(db, 1, "Soy alto cuando soy joven y corto cuando soy viejo. ¿Qué soy?", "Una vela", "Un árbol", "La vida", "Un lápiz", "Una vela");
        addPregunta(db, 1, "Un granjero tiene 17 ovejas. Todas mueren excepto 9. ¿Cuántas le quedan?", "9", "8", "17", "9", "Ninguna");
        addPregunta(db, 1, "¿Qué tiene que romperse antes de poder usarse?", "Un huevo", "Una promesa", "Un código", "Un huevo", "La ley");
        addPregunta(db, 1, "Aunque me veas en la calle, nunca he caminado. Siempre me llevan. ¿Qué soy?", "Un coche", "Un bebé", "Un coche", "Un zapato", "Una maleta");
        addPregunta(db, 1, "¿Qué número sigue en la secuencia: 2, 4, 6, 8, ...?", "10", "12", "9", "10", "11");
        addPregunta(db, 1, "¿Qué número sigue en la secuencia: 5, 10, 15, 20, ...?", "25", "30", "25", "22", "35");
        addPregunta(db, 1, "¿Qué número falta en la secuencia: 1, 2, 3, 4, ?, 6", "5", "7", "5", "0", "10");
        addPregunta(db, 1, "¿Completa la secuencia: 10, 9, 8, 7, ...?", "6", "11", "5", "6", "8");
        addPregunta(db, 1, "En un reloj, si la manecilla grande está en el 12 y la pequeña en el 3, ¿qué número sigue si la pequeña avanza una posición?", "4", "2", "1", "3", "4");
        addPregunta(db, 1, "¿Qué número sigue en la secuencia: 1, 1, 2, 2, 3, 3, ...?", "4", "3", "4", "5", "2");
        addPregunta(db, 1, "Si cuentas de 3 en 3, ¿qué número viene después del 9? 3, 6, 9, ...", "12", "10", "12", "15", "11");
        addPregunta(db, 1, "¿Qué número sigue en la secuencia: 99, 88, 77, ...?", "66", "55", "11", "66", "76");
        addPregunta(db, 1, "Completa la secuencia: 1, 3, 5, 7, ...?", "9", "8", "10", "9", "11");
        addPregunta(db, 1, "¿Qué número rompe la secuencia: 2, 4, 6, 7, 8, 10?", "7", "4", "10", "8", "7");
        addPregunta(db, 1, "Si un avión se estrella en la frontera entre EE. UU. y México, ¿dónde entierran a los supervivientes?", "No se entierran", "En EE. UU.", "En México", "No se entierran", "En su país de origen");
        addPregunta(db, 1, "¿Cuántos meses tienen 28 días?", "Todos los 12 meses", "Solo Febrero", "Uno", "Todos los 12 meses", "Dos");
        addPregunta(db, 1, "¿Qué letra sigue en la secuencia: A, B, C, D, ...?", "E", "F", "G", "E", null);
        addPregunta(db, 1, "Un hombre mira un retrato y dice: 'No tengo hermanos ni hermanas, pero el padre de ese hombre es el hijo de mi padre'. ¿Quién está en el retrato?", "Su hijo", "Él mismo", "Su padre", "Su hijo", "Su abuelo");
        addPregunta(db, 1, "Si hoy es lunes, ¿qué día será pasado mañana?", "Miércoles", "Martes", "Miércoles", "Jueves", "Domingo");
        addPregunta(db, 1, "Estás en una carrera y adelantas al segundo. ¿En qué posición estás ahora?", "Segundo", "Primero", "Tercero", "Segundo", "Último");
        addPregunta(db, 1, "¿De qué color son las mangas del chaleco rojo de Pepe?", "No tiene mangas", "Rojas", "Blancas", "No tiene mangas", "Negras");
        addPregunta(db, 1, "Hay 3 manzanas y coges 2. ¿Cuántas tienes?", "2", "1", "3", "2", "Ninguna");
        addPregunta(db, 1, "¿Qué pesa más, un kilo de plumas o un kilo de plomo?", "Pesan lo mismo", "El plomo", "Las plumas", "Pesan lo mismo", "Depende del volumen");
        addPregunta(db, 1, "Algunos meses tienen 31 días, otros 30. ¿Cuántos tienen 28?", "Todos", "Uno (Febrero)", "Todos", "Ninguno", "Dos");
        addPregunta(db, 1, "Tengo llaves, pero no abro puertas. Tengo espacio, pero no habitaciones. Puedes entrar, pero no salir. ¿Qué soy?", "Un teclado", "Un piano", "Un teclado", "Un mapa del tesoro", "Un acertijo");
        addPregunta(db, 1, "Dos madres y dos hijas van a pescar, pero solo pescan 3 peces. Si cada una se lleva un pez, ¿cómo es posible?", "Son 3 personas", "Una es abuela, otra madre y otra hija", "Son 3 personas", "Uno de los peces escapó", "Compartieron un pez");
        addPregunta(db, 1, "¿Qué se moja mientras seca?", "Una toalla", "El sol", "Una esponja", "El jabón", "Una toalla");
        addPregunta(db, 1, "Si lo nombras, lo rompes. Ya apareció antes, ¿recuerdas qué es?", "El silencio", "Un secreto", "Una promesa", "El silencio", "Un vaso");
        addPregunta(db, 1, "Tiene un cuello sin cabeza y un cuerpo sin piernas. ¿Qué es?", "Una botella", "Una camisa", "Una botella", "Una guitarra", "Una serpiente");
        addPregunta(db, 1, "Te sigue todo el día bajo el sol, pero desaparece cuando llega la noche. ¿Qué es?", "Tu sombra", "Tu reflejo", "El calor", "Tu sombra", "El cansancio");
        addPregunta(db, 1, "Lo compras para comer, pero nunca te lo comes. ¿Qué es?", "Un plato", "Sal", "Un tenedor", "Un plato", "Un menú");
        addPregunta(db, 1, "Vuela sin tener alas, y llora sin tener ojos. ¿Qué es?", "Una nube", "El viento", "Una cometa", "El tiempo", "Una nube");
        addPregunta(db, 1, "¿Qué palabra en el diccionario se escribe incorrectamente?", "La palabra 'incorrectamente'", "Hipopotomonstrosesquipedaliofobia", "La palabra 'incorrectamente'", "Erróneo", "Ninguna");
        addPregunta(db, 1, "¿Qué va hacia arriba y hacia abajo pero siempre permanece en el mismo lugar?", "Una escalera", "Un ascensor", "La temperatura", "Una escalera", "Un yo-yo");
        addPregunta(db, 1, "Completa la secuencia: Z, Y, X, W, ...", "V", "A", "U", "V", "B");
        addPregunta(db, 1, "¿Qué número sigue en la serie: 100, 90, 80, 70, ...?", "60", "50", "60", "110", "65");
        addPregunta(db, 1, "Completa la secuencia: B, D, F, H, ...", "J", "I", "G", "K", "J");
        addPregunta(db, 1, "Si un caracol sube 2 metros cada día y resbala 1 por la noche, ¿qué número sigue en la secuencia de su avance diario? 1, 2, 3,...", "4", "5", "4", "2", "3");
        addPregunta(db, 1, "¿Qué número sigue en la secuencia: 4, 8, 12, 16, ...?", "20", "22", "18", "24", "20");
        addPregunta(db, 1, "Observa el patrón: 1A, 2B, 3C, ... ¿Qué sigue?", "4D", "4A", "3D", "4D", "5D");
        addPregunta(db, 1, "Completa la secuencia: 20, 18, 16, 14, ...", "12", "13", "12", "10", "15");
        addPregunta(db, 1, "¿Qué letra falta? A, C, E, G, ...", "I", "H", "F", "J", "I");
        addPregunta(db, 1, "Sigue la secuencia de las teclas de un teléfono: 1, 4, 7, ... ¿Qué número está debajo del 7?", "*", "8", "0", "*", "#");
        addPregunta(db, 1, "Completa la secuencia: 12, 23, 34, 45, ...", "56", "55", "65", "56", "67");
        addPregunta(db, 1, "Un tren eléctrico viaja hacia el sur. ¿Hacia dónde va el humo?", "No produce humo", "Hacia el norte", "Hacia el sur", "No produce humo", "Hacia el este");
        addPregunta(db, 1, "Si en una pecera hay 10 peces y 5 de ellos se ahogan, ¿cuántos peces quedan?", "10", "5", "Ninguno", "10", "Los peces no se ahogan en agua");
        addPregunta(db, 1, "Un médico te receta 3 pastillas, una cada media hora. ¿En cuánto tiempo te las tomas todas?", "En 1 hora", "En 1 hora y media", "En media hora", "En 1 hora", "En 2 horas");
        addPregunta(db, 1, "¿Qué puedes sostener con tu mano derecha, pero nunca con tu mano izquierda?", "Tu mano izquierda", "Un secreto", "Tu codo izquierdo", "Tu mano izquierda", "El aire");
        addPregunta(db, 1, "Hay un gallo en la cima de un tejado. Pone un huevo. ¿Hacia qué lado cae el huevo?", "Los gallos no ponen huevos", "Hacia la derecha", "Hacia la izquierda", "Los gallos no ponen huevos", "No cae");
        addPregunta(db, 1, "Si tienes un tazón con seis manzanas y te llevas cuatro, ¿cuántas tienes?", "Cuatro", "Dos", "Seis", "Cuatro", "Ninguna");
        addPregunta(db, 1, "¿Cuántos animales de cada especie llevó Moisés en el arca?", "Ninguno, fue Noé", "Dos", "Uno", "Siete", "Ninguno, fue Noé");
        addPregunta(db, 1, "Antes de que se descubriera el Monte Everest, ¿cuál era la montaña más alta del mundo?", "El Monte Everest", "El K2", "El Mont Blanc", "El Monte Everest", "El Kilimanjaro");
        addPregunta(db, 1, "¿Es legal que un hombre se case con la hermana de su viuda?", "No, porque está muerto", "Sí, si se aman", "No, porque está muerto", "Depende del país", "Solo con permiso especial");
        addPregunta(db, 1, "Dividir 30 por 1/2 y sumar 10. ¿Cuál es el resultado?", "70", "25", "70", "45", "17.5");

        //NIVEL 2!!
        addPregunta(db, 2, "Completa la secuencia: 1, 4, 9, 16, 25, ...", "36", "32", "49", "36", "35");
        addPregunta(db, 2, "¿Qué número sigue en la secuencia: 2, 5, 4, 7, 6, 9, ...?", "8", "12", "8", "10", "7");
        addPregunta(db, 2, "Sigue la lógica: 3, 3, 6, 18, 72, ...", "360", "144", "216", "360", "90");
        addPregunta(db, 2, "¿Qué letra continúa la secuencia: U, D, T, C, C, ...?", "S", "E", "F", "S", "D");
        addPregunta(db, 2, "Completa la serie: 80, 40, 20, 10, ...", "5", "0", "2.5", "5", "1");
        addPregunta(db, 2, "Observa el patrón: 5, 6, 8, 11, 15, ... ¿Qué número sigue?", "20", "19", "20", "21", "22");
        addPregunta(db, 2, "Sigue la secuencia de Fibonacci: 1, 1, 2, 3, 5, 8, 13, ...", "21", "18", "20", "21", "23");
        addPregunta(db, 2, "¿Qué número rompe el patrón en: 3, 6, 9, 12, 16, 18?", "16", "9", "18", "12", "16");
        addPregunta(db, 2, "Descubre la lógica: 4, 7, 11, 16, 22, ... ¿Cuál es el siguiente?", "29", "27", "28", "29", "30");
        addPregunta(db, 2, "Completa la secuencia: 1, 10, 2, 9, 3, 8, ...", "4", "7", "10", "4", "5");
        addPregunta(db, 2, "Si 5 gatos cazan 5 ratones en 5 minutos, ¿cuántos minutos tarda 1 gato en cazar 1 ratón?", "5 minutos", "1 minuto", "25 minutos", "5 minutos", "10 minutos");
        addPregunta(db, 2, "Un hombre está en un cuarto oscuro con una caja de fósforos. Dentro hay una vela, una lámpara de aceite y una estufa de leña. ¿Qué enciende primero?", "El fósforo", "La vela", "La lámpara", "El fósforo", "La estufa");
        addPregunta(db, 2, "Hay 4 esquinas en un cuarto. En cada esquina hay un gato y frente a cada gato hay otros 3 gatos. ¿Cuántos gatos hay en total?", "4 gatos", "12 gatos", "16 gatos", "4 gatos", "7 gatos");
        addPregunta(db, 2, "Ana es la madre de Bea. Bea es la madre de Carla. ¿Qué es Ana para Carla?", "Su abuela", "Su tía", "Su hermana", "Su abuela", "Su prima");
        addPregunta(db, 2, "¿Qué tiene el principio de la eternidad, el final del tiempo, el inicio de todo fin y el final de toda carrera?", "La letra 'e'", "La muerte", "La letra 'e'", "El infinito", "El número cero");
        addPregunta(db, 2, "Dos personas viajan en coche. La menor es hija de la mayor, pero la mayor no es su padre. ¿Quién es?", "Su madre", "Su abuelo", "Su tío", "Su madre", "Su padrino");
        addPregunta(db, 2, "Si se necesitan 3 hombres para cavar un hoyo en 2 horas, ¿cuánto tardará 1 hombre en cavar el mismo hoyo?", "6 horas", "1 hora", "3 horas", "6 horas", "No puede hacerlo solo");
        addPregunta(db, 2, "Un padre tiene 40 años y su hijo 10. ¿Dentro de cuántos años la edad del padre será el doble que la del hijo?", "Dentro de 20 años", "Dentro de 10 años", "Dentro de 30 años", "Dentro de 20 años", "Nunca");
        addPregunta(db, 2, "En una carrera, si adelantas al que va en último lugar, ¿en qué posición te pones?", "Es imposible", "Último", "Penúltimo", "Es imposible", "Primero");
        addPregunta(db, 2, "Si tienes dos relojes de arena, uno de 7 minutos y otro de 4 minutos, ¿cómo medirías exactamente 9 minutos?", "Usando ambos", "Pones el de 7. Cuando acaba, pones el de 4. No funciona.", "Empiezas ambos a la vez. Cuando el de 4 acaba, le das la vuelta. Cuando el de 7 acaba, le das la vuelta al de 4 otra vez.", "Usando ambos", "No se puede");
        addPregunta(db, 2, "Entras en una habitación y sobre una mesa hay 2 manzanas, 3 peras, 4 naranjas y 1 plátano. ¿Cuántas 'frutas' tienes en la mano si coges las 2 manzanas y el plátano?", "3", "10", "2", "3", "4");
        addPregunta(db, 2, "Tengo un pulgar y cuatro dedos, pero no soy una mano. ¿Qué soy?", "Un guante", "Un pie", "Un guante", "Un rastrillo", "Una pinza");
        addPregunta(db, 2, "Si un guardia de seguridad miente los lunes, martes y miércoles, y dice la verdad el resto de la semana. ¿Qué día podría decir 'Mañana mentiré'?", "Domingo", "Lunes", "Jueves", "Miércoles", "Domingo");
        addPregunta(db, 2, "Me alimento del metal y resuelvo problemas. Mi giro es la clave. ¿Qué soy?", "Un destornillador", "Un taladro", "Una llave inglesa", "Un sacacorchos", "Un destornillador");
        addPregunta(db, 2, "Habla sin boca, oye sin oídos y responde en cualquier idioma. ¿Qué es?", "El eco", "Un teléfono", "El eco", "La radio", "Un libro");
        addPregunta(db, 2, "Si arrojas una piedra roja al Mar Negro, ¿qué le pasará a la piedra?", "Se hundirá y se mojará", "Se volverá negra", "Flotará", "Se disolverá", "Se hundirá y se mojará");
        addPregunta(db, 2, "En una estantería hay 6 libros de programación. Si el libro de Python está a la izquierda del de Java, y el de C++ a la derecha del de Python, ¿qué libro está en el medio?", "Python", "Java", "C++", "Python", "No se puede saber");
        addPregunta(db, 2, "Un hombre describe a sus hijas: 'Todas son rubias, menos dos. Todas son morenas, menos dos. Todas son pelirrojas, menos dos.' ¿Cuántas hijas tiene?", "3", "6", "4", "3", "2");
        addPregunta(db, 2, "¿Qué pregunta nunca podrás contestar con un 'sí'?", "¿Estás dormido?", "¿Estás muerto?", "¿Estás mintiendo?", "¿Estás dormido?", "¿Eres un robot?");
        addPregunta(db, 2, "Un detective encuentra un calendario con las palabras 'Marzo, Abril, Junio' escritas con sangre. ¿Quién es el principal sospechoso?", "Alguien llamado Majo", "El jardinero", "El carnicero", "Alguien llamado Majo", "Falta información");
        addPregunta(db, 2, "Esta secuencia se forma con los cubos de los números enteros. ¿Cuál sigue? 1, 8, 27, 64, ...", "125", "100", "125", "256", "81");
        addPregunta(db, 2, "¿Qué número sigue en la serie: 2, 6, 12, 20, 30, ...?", "42", "36", "40", "42", "50");
        addPregunta(db, 2, "Observa las letras en un teclado QWERTY. ¿Qué letra sigue a esta secuencia: A, S, D, F, ...?", "G", "H", "J", "K", "G");
        addPregunta(db, 2, "Completa la secuencia: 1A, 2C, 3F, 4J, ...", "5O", "5M", "5N", "5O", "5L");
        addPregunta(db, 2, "Sigue el patrón: 31, 28, 31, 30, 31, 30, ... ¿Qué número sigue?", "31", "29", "30", "31", "32");
        addPregunta(db, 2, "¿Qué número falta en la secuencia: 81, 64, 49, ?, 25, 16", "36", "42", "36", "38", "30");
        addPregunta(db, 2, "Descifra la lógica: 7, 10, 9, 12, 11, 14, ...", "13", "15", "13", "16", "12");
        addPregunta(db, 2, "¿Qué grupo de letras sigue en la serie? Z, YX, WVU, ...", "TSRQ", "RQPO", "UTSR", "TSRQ", "PONM");
        addPregunta(db, 2, "Sigue la secuencia de potencias de 2: 2, 4, 8, 16, 32, ...", "64", "48", "56", "64", "128");
        addPregunta(db, 2, "El patrón es 'multiplicar por 3 y restar 2'. Si empezamos en 4, ¿cuál es el tercer número de la secuencia? (4, 10, ...)", "28", "30", "28", "26", "32");
        addPregunta(db, 2, "Juan miente los lunes, martes y miércoles. El resto de la semana dice la verdad. Si un día dice 'Mañana mentiré', ¿qué día de la semana es?", "Miércoles", "Domingo", "Lunes", "Jueves", "Miércoles");
        addPregunta(db, 2, "Tienes 3 cajas mal etiquetadas (Manzanas, Naranjas, Mezcla). Si solo puedes sacar UNA fruta de UNA caja para saber el contenido de todas, ¿qué caja eliges?", "La de 'Mezcla'", "La de 'Manzanas'", "La de 'Naranjas'", "La de 'Mezcla'", "Cualquiera");
        addPregunta(db, 2, "Si la hija de Teresa es la madre de mi hija, ¿qué soy yo para Teresa?", "Su yerno", "Su hijo", "Su yerno", "Su nieto", "Su esposo");
        addPregunta(db, 2, "Cinco personas están en una habitación: un médico, un abogado, un policía, un bombero y un ingeniero. ¿Quién tiene más probabilidad de llevar un maletín?", "El abogado", "El médico", "El ingeniero", "El abogado", "El policía");
        addPregunta(db, 2, "Un libro de historia tiene 2 volúmenes, cada uno de 3cm de grosor. Si están uno al lado del otro en una estantería, ¿qué distancia recorre una polilla que empieza en la primera página del Vol. 1 y termina en la última del Vol. 2?", "Casi 0 cm", "6 cm", "3 cm", "Casi 0 cm", "Depende de la polilla");
        addPregunta(db, 2, "Un prisionero puede elegir entre tres puertas. Detrás de la primera hay un incendio. Detrás de la segunda, un asesino. Detrás de la tercera, un león que no ha comido en 3 años. ¿Qué puerta debe elegir?", "La del león", "La del asesino", "La del incendio", "La del león", "Ninguna");
        addPregunta(db, 2, "En el acertijo del granjero con el zorro, la gallina y el grano, ¿qué debe llevar obligatoriamente en el primer viaje para resolverlo?", "La gallina", "El zorro", "El grano", "La gallina", "Nada, va solo");
        addPregunta(db, 2, "Si 'ROMA' es 'AMOR', y '5231' es '1325', ¿qué es 'ZUMO'?", "OMUZ", "ZOMU", "OMUZ", "UMOZ", "MOZU");
        addPregunta(db, 2, "Dos padres y dos hijos van al cine. Compran solo 3 entradas y todos entran. ¿Cómo es posible?", "Son abuelo, padre e hijo", "Uno se coló", "El cine estaba vacío", "Son abuelo, padre e hijo", "Uno era un bebé");
        addPregunta(db, 2, "Un hombre vive en el décimo piso de un edificio. Todos los días toma el ascensor hasta la planta baja para ir a trabajar. Al volver, sube en ascensor hasta el séptimo piso y sube los tres restantes por la escalera. ¿Por qué?", "Porque no alcanza el botón del 10", "Para hacer ejercicio", "Porque el ascensor está roto", "Porque no alcanza el botón del 10", "Le gusta caminar");
        addPregunta(db, 2, "Cuanto más me quitas, más grande me vuelvo. ¿Qué soy?", "Un agujero", "Una deuda", "Un agujero", "La edad", "El conocimiento");
        addPregunta(db, 2, "Puedo ser rápido o lento, pero no tengo piernas. Te acompaño siempre, pero nunca te hablo. ¿Qué soy?", "El tiempo", "El pensamiento", "El tiempo", "La música", "Un coche");
        addPregunta(db, 2, "¿Qué tiene muchas agujas pero no sabe coser?", "Un pino", "Un reloj", "Un pino", "Un erizo", "Un cactus");
        addPregunta(db, 2, "Nazco del agua, pero si el agua me toca, muero. ¿Qué soy?", "La sal", "El hielo", "El vapor", "La sed", "La sal");
        addPregunta(db, 2, "Soy una palabra en español. Si me usas, me envías. Si me quitas la última letra, soy parte de tu rostro. ¿Qué soy?", "Carta", "Beso", "Carta", "Gesto", "Mirada");
        addPregunta(db, 2, "No tengo pulmones, pero necesito aire para vivir. No soy pesado, pero el agua no puede conmigo. ¿Qué soy?", "El fuego", "Una burbuja", "El fuego", "Un globo", "El viento");
        addPregunta(db, 2, "David y Goliat están en un bar. Piden dos cervezas. El camarero les sirve y dice: 'Son 5 euros'. ¿Quién paga?", "Goliat, porque David es una tarjeta", "David", "Goliat", "A partes iguales", "Goliat, porque David es una tarjeta");
        addPregunta(db, 2, "Si organizas las letras 'N U S O P A', ¿qué obtienes?", "El nombre de un país", "El nombre de un animal", "El nombre de una fruta", "El nombre de un animal", "El nombre de un país");
        addPregunta(db, 2, "Soy dueño de un río, pero no tengo agua. Tengo un arco, pero no flechas. Tengo una corona, pero no soy rey. ¿Qué soy?", "El abecedario", "Un violín", "Un árbol", "El abecedario", "Un mapa");
        addPregunta(db, 2, "Te sientas sobre mí, duermes en mí y te cepillas conmigo. ¿Qué son estas tres cosas?", "Una silla, una cama y un cepillo", "Madera", "Una silla, una cama y un cepillo", "Muebles", "Objetos de la casa");

        //NIVEL 3!!
        addPregunta(db, 3, "Un padre tiene el triple de la edad de su hijo. En 10 años, la edad del padre será solo el doble. ¿Qué edad tiene el padre actualmente?", "30 años", "45 años", "30 años", "35 años", "40 años");
        addPregunta(db, 3, "Estás frente a dos puertas: una lleva a la libertad y la otra a la perdición. Hay dos guardianes, uno siempre miente y el otro siempre dice la verdad. ¿Qué pregunta le harías a UNO de ellos para saber con certeza cuál es la puerta de la libertad?", "¿Qué puerta me diría el otro guardián que es la correcta?", "¿Esta es la puerta correcta?", "¿Tú dices la verdad?", "¿Qué puerta me señalaría el otro guardián si le pregunto cuál es la puerta de la perdición?","¿Qué puerta me diría el otro guardián que es la correcta?");
        addPregunta(db, 3, "Tres amigos (Luis, Mike, Sam) son de tres profesiones (médico, ingeniero, programador). Sam es más alto que el ingeniero. Mike es el más bajo de los tres. El programador es el más alto. ¿Quién es el médico?", "Luis", "Mike", "Sam", "Luis", "No se puede saber");
        addPregunta(db, 3, "En una isla, hay dos tribus: los Veraces (siempre dicen la verdad) y los Falsos (siempre mienten). Te encuentras con tres nativos. El primero dice: 'Los tres somos Falsos'. El segundo dice: 'Solo uno de nosotros es Veraz'. ¿Quién es el segundo nativo?", "Un Falso", "Un Veraz", "Un Falso", "Depende del tercero", "No hay suficiente información");
        addPregunta(db, 3, "Cuatro sospechosos son interrogados. A dice: 'C es el culpable'. B dice: 'Yo no fui'. C dice: 'D lo hizo'. D dice: 'C miente'. Si solo uno de ellos dice la verdad, ¿quién es el culpable?", "B", "A", "C", "D", "B");
        addPregunta(db, 3, "Ana, Beto y Carla tienen mascotas (perro, gato, pez) y viven en (Lima, Roma, París). 1) Ana no tiene el gato. 2) La persona en Lima tiene el pez. 3) Beto no vive en París y tiene el perro. ¿Quién vive en Roma?", "Beto", "Ana", "Beto", "Carla", "Falta información");
        addPregunta(db, 3, "Si se necesitan 5 máquinas durante 5 minutos para hacer 5 artilugios, ¿cuánto tiempo necesitarían 100 máquinas para hacer 100 artilugios?", "5 minutos", "100 minutos", "20 minutos", "5 minutos", "500 minutos");
        addPregunta(db, 3, "Un murciélago y una pelota cuestan 1,10€ en total. El murciélago cuesta 1,00€ más que la pelota. ¿Cuánto cuesta la pelota?", "0,05€", "0,10€", "1,00€", "0,05€", "0,50€");
        addPregunta(db, 3, "En un lago, hay un nenúfar que duplica su tamaño cada día. Si tarda 48 días en cubrir todo el lago, ¿cuántos días tarda en cubrir la mitad del lago?", "47 días", "24 días", "47 días", "36 días", "12 días");
        addPregunta(db, 3, "Un hombre tiene 53 calcetines en su cajón: 21 azules, 15 negros y 17 rojos. Las luces están apagadas. ¿Cuántos calcetines debe sacar para estar 100% seguro de tener al menos un par del mismo color?", "4 calcetines", "22 calcetines", "3 calcetines", "4 calcetines", "36 calcetines");
        addPregunta(db, 3, "Esta secuencia sigue un patrón factorial. ¿Qué número sigue? 1, 2, 6, 24, 120, ...", "720", "600", "240", "720", "5040");
        addPregunta(db, 3, "Descifra el patrón y completa la serie: 2, 3, 5, 7, 11, 13, ...", "17", "15", "19", "17", "16");
        addPregunta(db, 3, "¿Qué número sigue en la secuencia: 1, 4, 27, 256, ...?", "3125", "625", "1024", "3125", "2401");
        addPregunta(db, 3, "Completa la secuencia: 0, 1, 1, 2, 4, 7, 13, ...", "24", "20", "21", "24", "26");
        addPregunta(db, 3, "Observa el patrón y encuentra el número que falta: 4, 8, 10, 20, 22, ?, 46", "44", "30", "44", "32", "40");
        addPregunta(db, 3, "Los números de esta secuencia son el resultado de sumar los dos números anteriores y restarle 1. ¿Cuál es el siguiente? 2, 4, 5, 8, 12, ...", "19", "20", "18", "19", "21");
        addPregunta(db, 3, "Sigue la lógica: Enero = 5, Marzo = 5, Abril = 5, Mayo = 4. ¿Cuánto es Junio?", "4", "5", "3", "6", "4");
        addPregunta(db, 3, "¿Qué número completa el último grupo? (2, 6, 18) (3, 9, 27) (4, 12, ?)", "36", "48", "24", "36", "40");
        addPregunta(db, 3, "La secuencia se crea con el dígito central de la multiplicación de un número por sí mismo (5x5=25 -> 2). 4->6 (4x4=16), 5->2 (5x5=25), 6->3 (6x6=36), 7->4 (7x7=49). ¿Qué número corresponde al 8?", "6", "8", "4", "6", "2");
        addPregunta(db, 3, "Completa la secuencia: 61, 52, 63, 94, 46, ...", "18", "58", "18", "65", "100");
        addPregunta(db, 3, "Un explorador es capturado y condenado a muerte. Debe elegir una de tres habitaciones. La 1 está llena de fuego. La 2 está llena de asesinos con rifles cargados. La 3 está llena de leones que no han comido en 3 años. ¿Cuál es la más segura?", "La habitación 3", "La habitación 1", "La habitación 2", "La habitación 3", "Ninguna");
        addPregunta(db, 3, "Tengo 6 caras, pero no uso maquillaje. Tengo 21 ojos (puntos), pero no puedo ver. ¿Qué soy?", "Un dado", "Una baraja de cartas", "Un dado", "Un calendario", "Una piña");
        addPregunta(db, 3, "Pesa lo mismo tener un kilogramo de oro o un kilogramo de plumas. Pero, si dejas caer ambos desde la misma altura, ¿cuál golpeará el suelo primero (en condiciones normales, no en vacío)?", "El kilogramo de oro", "El kilogramo de plumas", "Llegan al mismo tiempo", "El kilogramo de oro", "Ninguno");
        addPregunta(db, 3, "Si se necesitan 8 obreros para construir un muro en 10 horas, ¿cuántas horas tardarían 5 obreros en construir el mismo muro?", "16 horas", "10 horas", "12.5 horas", "16 horas", "8 horas");
        addPregunta(db, 3, "En la suma de criptoaritmética 'SEND + MORE = MONEY', donde cada letra es un dígito único del 0 al 9. ¿Qué dígito representa la letra 'O'?", "0", "1", "9", "0", "5");
        addPregunta(db, 3, "Si giras 90 grados a la derecha, luego 180 grados, luego 90 grados a la izquierda, ¿en qué dirección estás mirando ahora en comparación con el inicio?", "En la dirección opuesta", "En la misma dirección", "Hacia la derecha", "En la dirección opuesta", "Hacia la izquierda");
        addPregunta(db, 3, "Un granjero quiere cruzar un río con un zorro, una gallina y un saco de grano. Su bote es pequeño y solo puede llevar un ítem a la vez. ¿Cuál es el número MÍNIMO de viajes de ida (de una orilla a la otra) que debe hacer para pasar todo?", "4 viajes de ida", "3 viajes de ida", "5 viajes de ida", "4 viajes de ida", "No es posible");
        addPregunta(db, 3, "Cinco amigos compiten en una carrera. Juan llegó antes que María. Pedro llegó justo después de Juan. Ana llegó antes que Juan. David llegó después de Pedro. ¿Quién llegó en tercer lugar?", "Pedro", "Juan", "Pedro", "María", "David");
        addPregunta(db, 3, "Imagínate que estás en una habitación sin puertas ni ventanas, que se está llenando de agua. Tienes una cuchara, un tenedor y un cuchillo. ¿Cómo sales?", "Dejas de imaginar", "Nadas hacia arriba", "Usas la cuchara para achicar agua", "Dejas de imaginar", "Rompes la pared con el cuchillo");
        addPregunta(db, 3, "Un reloj de pared da 6 campanadas en 5 segundos. ¿Cuántos segundos tardará en dar 12 campanadas?", "11 segundos", "10 segundos", "12 segundos", "11 segundos", "9 segundos");
        addPregunta(db, 3, "Cuatro amigos (Alex, Ben, Chris, Dan) se sientan en una mesa redonda. Alex está frente a Chris. Ben está a la derecha de Alex. ¿Quién está a la izquierda de Chris?", "Dan", "Alex", "Ben", "Dan",null);
        addPregunta(db, 3, "Un coche hace un viaje de ida a 60 km/h y el viaje de vuelta por el mismo camino a 40 km/h. ¿Cuál es su velocidad media para todo el viaje?", "48 km/h", "50 km/h", "48 km/h", "52 km/h", "45 km/h");
        addPregunta(db, 3, "Tienes una jarra de 5 litros y otra de 3 litros, sin marcas. Necesitas medir exactamente 4 litros de agua de un río. ¿Cuál es el primer paso absolutamente necesario?", "Llenar la jarra de 5 litros", "Llenar la jarra de 3 litros", "Llenar la jarra de 5 litros", "Llenar ambas jarras", "Es imposible");
        addPregunta(db, 3, "En el acertijo de los 3 interruptores y 3 bombillas, donde solo puedes entrar al cuarto una vez, ¿qué acción clave te permite identificar una de las bombillas sin verla encendida?", "Tocarla para ver si está caliente", "Escuchar el zumbido", "Mirar el color del filamento", "Tocarla para ver si está caliente", "Agitar la bombilla");
        addPregunta(db, 3, "Hay tres cajas con caramelos. Una dice 'MENTA', otra 'ANÍS' y la última 'MEZCLA'. Todas están mal etiquetadas. Sacas un solo caramelo de la caja 'MEZCLA' y es de menta. ¿Qué contiene la caja etiquetada 'ANÍS'?", "La mezcla", "Menta", "Anís", "La mezcla", "Caramelos de menta y anís");
        addPregunta(db, 3, "Si me dices una mentira, te ahorco. Si me dices una verdad, te decapito. ¿Qué debes decirme para salvarte?", "'Me ahorcarás'", "'Me decapitarás'", "'Me dejarás libre'", "'Me ahorcarás'", "'No diré nada'");
        addPregunta(db, 3, "Una familia tiene varios hijos. Cada hijo tiene al menos una hermana y un hermano. ¿Cuál es el número mínimo de hijos e hijas en la familia?", "2 hijos y 2 hijas", "1 hijo y 1 hija", "2 hijos y 1 hija", "1 hijo y 2 hijas", "2 hijos y 2 hijas");
        addPregunta(db, 3, "Cuatro músicos están en una banda: Juan (guitarra), Pedro (batería), Ana (bajo), y Lucía (voz). 1) El baterista es primo de Juan. 2) Lucía es hermana del bajista. 3) Pedro no conoce a Ana. ¿Quién es el baterista?", "Pedro", "Juan", "Pedro", "Ana", "Lucía");
        addPregunta(db, 3, "Pienso en un número. Lo multiplico por 3, le resto 6, y divido el resultado por 3. Obtengo el número original menos 2. ¿Qué número pensé?", "Cualquier número", "7", "10", "Cualquier número", "0");
        addPregunta(db, 3, "En una carrera, justo antes de llegar a la meta, adelantas al segundo. ¿En qué posición terminas?", "Segundo", "Primero", "Segundo", "Tercero", "Depende de si te adelantan");
        addPregunta(db, 3, "Encuentra el siguiente número en la secuencia: 1, 5, 14, 30, 55, ...", "91", "81", "90", "91", "100");
        addPregunta(db, 3, "Completa la secuencia de letras: D, R, M, F, S, L, ...", "S", "T", "D", "M", "S");
        addPregunta(db, 3, "Observa el patrón: 2, 4, 16, ... ¿Qué número sigue si la lógica es 'elevar al cuadrado el número anterior'?", "No es la lógica correcta", "256", "64", "128", "256");
        addPregunta(db, 3, "¿Qué número sigue en la serie: 1, 2, 3, 6, 11, 20, 37, ...?", "68", "57", "68", "74", "61");
        addPregunta(db, 3, "La secuencia es: 101, 112, 131, 415, 161, ... ¿Cuál es el patrón?", "Son números que se leen igual al revés", "Son números primos", "Son números capicúa", "Son números que se leen igual al revés", "La suma de sus dígitos es un primo");
        addPregunta(db, 3, "Completa la serie: 2, 5, 11, 23, 47, ...", "95", "94", "95", "96", "97");
        addPregunta(db, 3, "El código es el siguiente: A=1, B=2, ..., Z=26. Si 'CASA' = 1+19+1+3 = 24. ¿Qué vale 'PERRO'?", "70", "69", "70", "71", "72");
        addPregunta(db, 3, "La secuencia se basa en la cantidad de segmentos de un display de 7 segmentos para cada dígito: 0->6, 1->2, 2->5, 3->5, 4->4. ¿Qué número sigue para el 5?", "5", "6", "4", "5", "7");
        addPregunta(db, 3, "Sigue el patrón: 1, 11, 21, 1211, 111221, ...", "312211", "211211", "311221", "312211", "132112");
        addPregunta(db, 3, "¿Qué número falta en el centro del último triángulo? (Arriba:6, Izq:4, Der:2 -> Centro:12), (Arriba:5, Izq:3, Der:3 -> Centro:12), (Arriba:8, Izq:4, Der:2 -> Centro:?)", "16", "14", "15", "16", "18");
        addPregunta(db, 3, "Un hombre y su hijo tienen un accidente de coche. El padre muere y llevan al hijo al hospital. El cirujano que lo va a operar exclama: '¡No puedo operarlo, es mi hijo!'. ¿Cómo es posible?", "El cirujano es su madre", "El cirujano es su padrastro", "Es un fantasma", "El cirujano es su madre", "El hombre del coche no era su padre biológico");
        addPregunta(db, 3, "Si un ladrillo pesa 1 kg más medio ladrillo, ¿cuánto pesa un ladrillo y medio?", "3 kg", "2 kg", "2.5 kg", "3 kg", "4 kg");
        addPregunta(db, 3, "Hay 10 pájaros en una rama. Un cazador dispara y mata a uno. ¿Cuántos pájaros quedan en la rama?", "Ninguno", "9", "1", "Ninguno", "Depende de si los otros eran sordos");
        addPregunta(db, 3, "En un torneo de tenis de eliminación directa con 100 participantes, ¿cuántos partidos se deben jugar en total para determinar al campeón?", "99 partidos", "100 partidos", "99 partidos", "50 partidos", "199 partidos");
        addPregunta(db, 3, "Si la palabra 'CÓDIGO' se cifra como 'FQGLLO', ¿cómo se cifraría 'PISTA'?", "SLVWD", "SLVWD", "RKRSZ", "QJTSB", "SMRWE");
        addPregunta(db, 3, "¿Qué número de cuatro dígitos, si se multiplica por 4, da como resultado el mismo número con los dígitos en orden inverso?", "2178", "1089", "2178", "1728", "2197");
        addPregunta(db, 3, "Si tardo 8 minutos en llegar a la parada de autobús, y el autobús pasa cada 10 minutos, ¿cuál es la probabilidad máxima de que tenga que esperar menos de 1 minuto?", "10%", "20%", "5%", "10%", "1%");
        addPregunta(db, 3, "Un caracol está en el fondo de un pozo de 30 metros. Cada día sube 3 metros, pero por la noche resbala y baja 2 metros. ¿Cuántos días tarda en salir del pozo?", "28 días", "30 días", "27 días", "28 días", "29 días");
        addPregunta(db, 3, "Hay 12 monedas, una de las cuales es falsa (pesa más o menos que las demás). Con una balanza de dos platillos, ¿cuál es el mínimo de pesadas necesarias para encontrar la moneda falsa?", "3 pesadas", "4 pesadas", "3 pesadas", "2 pesadas", "6 pesadas");
        addPregunta(db, 3, "Un hombre entra a un bar y pide un vaso de agua. El camarero saca una escopeta y le apunta. El hombre dice 'Gracias' y se va. ¿Por qué?", "El hombre tenía hipo", "El camarero estaba loco", "Era una prueba", "El hombre tenía hipo", "Era un bar de vaqueros");

        //NIVEL 4
        addPregunta(db, 4, "En una mesa hay cuatro cartas: A, B, C y D. Cada una tiene un número en una cara y un color en la otra. Ves 'A', 'B', '4' y '7'. ¿Qué dos cartas necesitas voltear como mínimo para verificar la regla: 'Si una carta tiene una vocal en una cara, entonces tiene un número par en la otra'?", "La 'A' y el '7'", "La 'A' y la 'B'", "La 'A' y el '4'", "La 'A' y el '7'", "Todas las cartas");
        addPregunta(db, 4, "Cinco piratas (Barbarroja, Drake, Morgan, Jack, Anne) entierran un tesoro en una de cinco islas (Tortuga, Nassau, Córcega, Ítaca, Creta). Barbarroja no está en Nassau. Morgan usa un mapa que no lleva a Tortuga ni a Creta. Drake está al oeste de la isla de Jack. Anne solo navega a Córcega. Si cada pirata está en una isla distinta, ¿dónde está el tesoro de Morgan?", "Ítaca", "Nassau", "Tortuga", "Ítaca", "Córcega");
        addPregunta(db, 4, "Hay 4 sospechosos de un hackeo: Neo, Trinity, Morfeo, Cypher. Cada uno usó un SO diferente (Linux, Windows, MacOS, BSD) y atacó un servidor diferente (Banco, Hospital, Gobierno, Red Eléctrica). 1) El hacker de Linux atacó al Gobierno. 2) Trinity usó MacOS. 3) El servidor del Hospital fue atacado desde un sistema BSD. 4) Cypher atacó el Banco usando Windows. ¿Qué servidor atacó Trinity?", "La Red Eléctrica", "El Gobierno", "El Hospital", "El Banco", "La Red Eléctrica");
        addPregunta(db, 4, "Tres dioses A, B, y C se llaman Verdad, Falso, y Aleatorio en algún orden. Verdad siempre dice la verdad, Falso siempre miente, y Aleatorio dice la verdad o miente al azar. ¿Cuál es la pregunta de tipo SÍ/NO que le harías a B para identificar a Aleatorio con certeza?", "'Si te pregunto si A es Aleatorio, ¿responderías 'sí'?'", "'¿Es A más aleatorio que C?'", "'¿Responderías 'sí' a esta pregunta?'", "'Si te pregunto si A es Aleatorio, ¿responderías 'sí'?'", "Es imposible saberlo con una pregunta");
        addPregunta(db, 4, "Un número 'vampiro' de 4 dígitos se factoriza en dos 'colmillos' de 2 dígitos usando todos los dígitos del número original (ej: 1260 = 21 * 60). ¿Cuál de estos es un número vampiro?", "1395", "1426", "1532", "1395", "1672");
        addPregunta(db, 4, "Tienes 10 pilas de 10 monedas cada una. Todas las monedas pesan 10 gramos, excepto las de una pila, donde todas son falsas y pesan 9 gramos. Usando una balanza digital una sola vez, ¿cómo identificas la pila falsa?", "Tomas 1 moneda de la pila 1, 2 de la 2, 3 de la 3...", "Tomas una moneda de cada pila", "Pesas una pila completa al azar", "Tomas 1 moneda de la pila 1, 2 de la 2, 3 de la 3...", "Es imposible con una sola pesada");
        addPregunta(db, 4, "Un hombre es encontrado muerto en un campo de nieve. Las únicas huellas son un conjunto de vías paralelas. La causa de la muerte no es hipotermia ni violencia. ¿Qué le pasó?", "Su paracaídas no se abrió", "Fue atropellado por un tren", "Se cayó de una silla de ruedas", "Su paracaídas no se abrió", "Murió de un ataque al corazón");
        addPregunta(db, 4, "En una sala hay 100 personas y 100 interruptores numerados. La persona 1 pulsa todos los interruptores. La persona 2 pulsa los interruptores 2, 4, 6, 8... La persona 3 pulsa los 3, 6, 9... y así hasta la persona 100. Al final, ¿qué interruptores quedarán encendidos?", "Los que son cuadrados perfectos (1, 4, 9...)", "Los números primos", "Los números pares", "Los que son cuadrados perfectos (1, 4, 9...)", "Todos los impares");
        addPregunta(db, 4, "Una célula se divide en dos cada minuto. Si empiezas con una célula en un frasco y a las 12:00 PM el frasco está lleno, ¿a qué hora estaba el frasco medio lleno?", "11:59 AM", "11:30 AM", "11:59 AM", "11:00 AM", "11:45 AM");
        addPregunta(db, 4, "Un hombre tiene dos cuerdas. Cada una tarda exactamente 1 hora en quemarse por completo, pero no se queman a un ritmo uniforme. ¿Cómo puede medir exactamente 45 minutos?", "Prende una por ambos extremos y la otra por uno. Cuando la primera se consume (30 min), prende el otro extremo de la segunda.", "Corta una cuerda en 3/4", "Prende una y espera a que se queme la mitad", "Prende una por ambos extremos y la otra por uno. Cuando la primera se consume (30 min), prende el otro extremo de la segunda.", "Es imposible");
        addPregunta(db, 4, "Esta secuencia se basa en el número de letras de los números en español (Uno, Dos, Tres...). ¿Qué número sigue en la secuencia: 3, 3, 4, 6, 5, 4, 5, ...?", "4", "5", "6", "4", "3");
        addPregunta(db, 4, "Completa la secuencia: O, T, T, F, F, S, S, E, ...", "N", "T", "O", "N", "F");
        addPregunta(db, 4, "Sigue la lógica: 1, 3, 4, 7, 11, 18, ...", "29", "25", "29", "31", "27");
        addPregunta(db, 4, "¿Cuál es el siguiente término en esta secuencia auto-referencial? 1, 11, 21, 1211, 111221, ...", "312211", "13112221", "312211", "21221311", "11122131");
        addPregunta(db, 4, "La secuencia es: 1, 20, 3, 400, 5, 8000, ... ¿Qué número sigue?", "7", "160000", "7", "16000", "9");
        addPregunta(db, 4, "Los números son posiciones en la espiral de Ulam. Empezando en 1 en el centro, 2 a la derecha, 3 arriba... ¿Qué propiedad comparten los números en la diagonal noreste (3, 13, 31...)?", "Son de la forma n^2 - n + 1", "Son todos primos", "Son de la forma 4n^2-2n+1", "Son de la forma n^2 - n + 1", "Son impares consecutivos");
        addPregunta(db, 4, "Observa la secuencia: 5, 8, 13, 21, 34. Si esta es una parte de la secuencia de Fibonacci, ¿qué número iría dos posiciones ANTES del 5?", "2", "3", "2", "1", "0");
        addPregunta(db, 4, "Esta secuencia representa el número de regiones en las que un círculo es dividido por n cuerdas (máximo número de regiones). 1 cuerda -> 2, 2 cuerdas -> 4, 3 cuerdas -> 7. ¿Cuántas regiones con 4 cuerdas?", "11", "10", "11", "12", "9");
        addPregunta(db, 4, "Descifra el patrón: 77 -> 49, 35 -> 15, 28 -> 16, 99 -> 81. ¿A qué es igual 14?", "4", "8", "4", "10", "14");
        addPregunta(db, 4, "¿Qué letra sigue en esta secuencia lógica? C, S, D, N, V, ...", "S", "O", "T", "S", "P");
        addPregunta(db, 4, "Si A, B, y C son dígitos distintos tales que la suma de 3 números de 2 dígitos 'AB + CA = BC' es correcta. ¿Cuál es el valor de A+B+C?", "18", "15", "18", "21", "12");
        addPregunta(db, 4, "Un entero positivo 'n' es 'perfecto' si es igual a la suma de sus divisores propios. 6 es perfecto (1+2+3=6). ¿Cuál de los siguientes números también es perfecto?", "28", "12", "24", "28", "30");
        addPregunta(db, 4, "¿Cuántos ceros hay al final de 100! (factorial de 100)?", "24", "20", "25", "24", "10");
        addPregunta(db, 4, "En un torneo de ajedrez de 6 jugadores, todos juegan contra todos una vez. ¿Cuántos partidos se juegan en total?", "15", "30", "15", "12", "20");
        addPregunta(db, 4, "Un número de Armstrong es un número de n dígitos que es igual a la suma de sus dígitos elevados a la n-ésima potencia. Por ejemplo, 153 = 1^3 + 5^3 + 3^3. ¿Cuál de los siguientes es un número de Armstrong?", "1634", "1234", "1634", "2048", "1000");
        addPregunta(db, 4, "Si 'x', 'y' y 'z' son los lados de un triángulo rectángulo y también son enteros (terna pitagórica), y x=9, ¿cuál es un posible valor para el área del triángulo?", "54", "60", "54", "45", "81");
        addPregunta(db, 4, "Si 'p' y 'q' son números primos tales que p+q=32, ¿cuál es el valor máximo posible de p*q?", "247", "255", "247", "253", "231");
        addPregunta(db, 4, "Un programador escribe un código que genera números. Empieza con el 1. El siguiente número es la suma de los cubos de los dígitos del número anterior. El programa se detiene si el número se repite. ¿En qué número se detiene el programa si empieza en 2?", "370", "153", "370", "407", "1");
        addPregunta(db, 4, "El problema de Monty Hall: Hay 3 puertas. Detrás de una hay un coche y detrás de las otras dos, cabras. Eliges una puerta (p.ej., la 1). El presentador, que sabe qué hay detrás, abre otra puerta (p.ej., la 3) que tiene una cabra. Luego te pregunta si quieres cambiar tu elección a la puerta 2. ¿Qué deberías hacer?", "Cambiar de puerta", "Quedarte con la puerta original", "Da igual, la probabilidad es 50/50", "Cambiar de puerta", "Depende de la puerta que elija el presentador");
        addPregunta(db, 4, "Tienes 12 bolas de billar idénticas en apariencia. Una de ellas es ligeramente más pesada o más ligera que las demás. Usando una balanza de dos platos, ¿cuál es el mínimo número de pesadas para encontrar la bola diferente y saber si pesa más o menos?", "3 pesadas", "4 pesadas", "2 pesadas", "3 pesadas", "5 pesadas");
        addPregunta(db, 4, "En el puzzle de los 5 prisioneros en fila (con 3 sombreros blancos y 2 negros), si el prisionero de más atrás (que ve 4 sombreros) ve dos sombreros negros en los de adelante, ¿qué puede deducir con certeza sobre su propio sombrero?", "Que es blanco", "Que es negro", "Nada con certeza", "Que es blanco", "Que el de adelante es blanco");
        addPregunta(db, 4, "Un hombre empuja su coche. Se detiene frente a un hotel y pierde toda su fortuna. ¿Por qué?", "Está jugando al Monopoly", "Chocó contra el hotel", "La grúa era muy cara", "Está jugando al Monopoly", "El hotel era suyo y estaba en bancarrota");
        addPregunta(db, 4, "Cuatro personas (P1, P2, P3, P4) necesitan cruzar un puente de noche con una sola linterna. Solo pueden cruzar 1 o 2 personas a la vez. P1 tarda 1 min, P2 2 min, P3 5 min y P4 10 min. Cuando cruzan dos, van a la velocidad del más lento. ¿Cuál es el tiempo mínimo para que todos crucen?", "17 minutos", "19 minutos", "15 minutos", "17 minutos", "21 minutos");
        addPregunta(db, 4, "Estás en una habitación con dos puertas. Una lleva al cielo, la otra al infierno. Hay dos guardianes, uno siempre miente y el otro siempre dice la verdad. No sabes quién es quién. Le haces una sola pregunta a un solo guardián y te responde 'No'. ¿A qué puerta te diriges?", "A la puerta que no señaló", "A la puerta que señaló", "A la puerta que no señaló", "Es imposible saberlo", "A la otra puerta");
        addPregunta(db, 4, "Si tienes 3 cajas opacas. Una contiene 2 monedas de oro, otra 2 de plata, y la tercera 1 de oro y 1 de plata. Las etiquetas ('OO', 'PP', 'OP') están todas mal. Sacas una moneda de una caja y es de oro. ¿Cuál es la probabilidad de que la otra moneda en ESA MISMA caja también sea de oro?", "2/3", "1/2", "1/3", "2/3", "1");
        addPregunta(db, 4, "Un hombre yace muerto en un charco de agua con un trozo de madera al lado, en una cabaña en una ladera de una montaña. No hay señales de lucha. ¿Cómo murió?", "Se apuñaló con un carámbano de hielo", "La cabaña es la de un teleférico que se detuvo bruscamente", "Se ahogó y la madera es un fósforo", "Se apuñaló con un carámbano de hielo", "Fue un suicidio ritual");
        addPregunta(db, 4, "En un tablero de ajedrez (8x8), si colocas un caballo en la esquina a1, ¿cuál es el número mínimo de movimientos que necesita para llegar a la esquina opuesta h8?", "6 movimientos", "7 movimientos", "8 movimientos", "6 movimientos", "5 movimientos");
        addPregunta(db, 4, "Un sultán encierra a 100 de sus sabios. Les pondrá un sombrero rojo o azul. Cada sabio podrá ver los sombreros de los demás, pero no el suyo. Empezando por el último, dirá un color. Si acierta, vive. Si no, muere. La noche anterior pueden pactar una estrategia. ¿Cuál es la estrategia que salva al máximo número de sabios garantizado?", "El primero cuenta los sombreros rojos que ve...", "Todos gritan 'rojo'", "El primero cuenta los sombreros rojos que ve...", "No hay estrategia posible", "El primero describe al segundo");
        addPregunta(db, 4, "Un hombre es encontrado muerto en el desierto junto a una mochila. La mochila está cerrada y no tiene nada inusual. No hay huellas alrededor, excepto las suyas. La causa de la muerte no es deshidratación ni calor. ¿Qué hay en la mochila?", "Un paracaídas que no se abrió", "Un equipo de buceo", "Un paracaídas que no se abrió", "Un kit de supervivencia vacío", "Una botella de veneno");
        addPregunta(db, 4, "Si 'A' y 'B' son dos números enteros aleatorios entre 1 y 100, ¿cuál es la probabilidad de que A+B sea mayor que 100?", "Ligeramente menor que 1/2", "Exactamente 1/2", "Ligeramente mayor que 1/2", "Ligeramente menor que 1/2", "Depende de los números");
        addPregunta(db, 4, "Descifra esta secuencia 'look-and-say' modificada y encuentra el siguiente término: 4, 14, 1114, 3114, 132114, ...", "1113122114", "311311222114", "1113122114", "13211414", "4132114");
        addPregunta(db, 4, "Esta secuencia se basa en la primera letra de los planetas del sistema solar, empezando desde el Sol. ¿Qué letra sigue? M, V, T, M, J, ...", "S", "U", "N", "P", "S");
        addPregunta(db, 4, "Completa la serie: 1, 4, 13, 40, 121, ...", "364", "242", "364", "363", "484");
        addPregunta(db, 4, "La secuencia es 2, 3, 6, 1, 8, 6, 8, ... ¿Cuál es el patrón?", "Dígitos de Pi empezando en la posición 3", "Dígitos del número e", "Dígitos de la raíz cuadrada de 2", "Dígitos de Pi empezando en la posición 3", "Es una secuencia aleatoria");
        addPregunta(db, 4, "¿Qué número sigue en la secuencia de Conway? 1, 1, 2, 2, 3, 4, 4, 4, 5, 6, 7, 7, ...?", "8", "5", "6", "8", "9");
        addPregunta(db, 4, "Esta secuencia se basa en la topología. Representa el número de trazos de lápiz necesarios para escribir el número. 0->1, 1->1, 2->1, 3->1, 4->2, 5->1, 6->1, 7->1, 8->1. ¿Cuántos trazos para el 9?", "1", "2", "3", "1", "0");
        addPregunta(db, 4, "Observa el patrón: 1 = R, 2 = A, 3 = A, 4 = R, 5 = A. ¿Qué letra corresponde al 6?", "R", "A", "I", "R", "E");
        addPregunta(db, 4, "¿Qué número no pertenece a esta serie? 2, 3, 5, 7, 11, 13, 15, 17", "15", "7", "2", "15", "11");
        addPregunta(db, 4, "La secuencia es el número de letras en el nombre de los colores del arcoíris en español (Rojo, Naranja...). 4, 7, 8, 5, 3, 6... ¿Qué número sigue?", "7", "5", "4", "7", "8");
        addPregunta(db, 4, "¿Cuál es el siguiente número en la secuencia de la 'constante de Kaprekar'? 6174, ...", "6174", "495", "6174", "1089", "0");
        addPregunta(db, 4, "Dos trenes, cada uno de 500m de largo, viajan uno hacia el otro en vías paralelas. El tren A viaja a 60 km/h y el tren B a 90 km/h. ¿Cuánto tiempo transcurre desde que sus locomotoras se encuentran hasta que sus vagones de cola se cruzan?", "24 segundos", "30 segundos", "18 segundos", "24 segundos", "1 minuto");
        addPregunta(db, 4, "Si un reloj funciona perfectamente pero tiene las manecillas de la hora y de los minutos intercambiadas, ¿cuántas veces al día mostrará la hora correcta?", "22 veces", "24 veces", "2 veces", "22 veces", "44 veces");
        addPregunta(db, 4, "En un sistema de numeración de base 4, ¿cómo se escribe el número 27 (en base 10)?", "123", "321", "123", "403", "111");
        addPregunta(db, 4, "Si el día después de pasado mañana es cuatro días antes del lunes, ¿qué día es hoy?", "Lunes", "Martes", "Miércoles", "Lunes", "Domingo");
        addPregunta(db, 4, "Una sandía pesa 10 kg y es 99% agua. Se deja al sol y parte del agua se evapora, de modo que ahora es 98% agua. ¿Cuánto pesa ahora la sandía?", "5 kg", "9.8 kg", "9.9 kg", "5 kg", "2 kg");
        addPregunta(db, 4, "Si se lanzan dos dados estándar de 6 caras, ¿cuál es la probabilidad de que la suma de los números sea un número primo?", "15/36", "12/36", "15/36", "17/36", "7/36");
        addPregunta(db, 4, "Imagina un cubo de 3x3x3. Pintas toda la superficie exterior de rojo. Luego lo cortas en 27 cubos más pequeños de 1x1x1. ¿Cuántos de los cubos pequeños no tienen ninguna cara pintada?", "1", "8", "6", "1", "27");
        addPregunta(db, 4, "Encuentra el valor de '?' en la ecuación de criptoaritmética: 'UNO' + 'UNO' + 'UNO' = 'TRES'. Si O=5 y S=1.", "El valor de T es 2", "El valor de U es 7", "El valor de R es 8", "El valor de T es 2", "El valor de E es 3");
        addPregunta(db, 4, "Si 'p' es un número primo, ¿cuántos factores tiene el número p^4?", "5", "4", "3", "5", "p");

        //NIVEL 5
        addPregunta(db, 5, "Paradoja de Newcomb: Un superordenador te ofrece dos cajas. La A es transparente y contiene 1.000€. La B es opaca y contiene 1.000.000€ o nada. El ordenador ha predicho tu elección. Si predijo que cogerías ambas, la caja B está vacía. Si predijo que solo cogerías la B, la B contiene el millón. ¿Qué elección maximiza tu ganancia teórica?", "Coger solo la caja B", "Coger ambas cajas", "Coger solo la caja B", "Coger solo la caja A", "No coger ninguna");
        addPregunta(db, 5, "El Problema de la Parada (Halting Problem) es indecidible. Imagina un programa 'Verifica(P)' que determina si otro programa 'P' se detendrá o entrará en un bucle infinito. Ahora creas un programa 'Paradoja(P)' que entra en un bucle si 'Verifica(P)' dice que se detendrá, y se detiene si 'Verifica(P)' dice que entrará en bucle. ¿Qué pasa si ejecutas 'Paradoja(Paradoja)'?", "Crea una contradicción lógica irresoluble", "Se detiene", "Entra en un bucle infinito", "Crea una contradicción lógica irresoluble", "Depende del lenguaje de programación");
        addPregunta(db, 5, "La Paradoja del Ahorcado Inesperado: Un prisionero será ahorcado la próxima semana (L-V), en un día que será una sorpresa. El prisionero razona que no puede ser el viernes (no sería sorpresa), ni el jueves, etc. y concluye que no lo pueden ahorcar. El miércoles, el verdugo llega y es una total sorpresa. ¿Dónde falló la lógica del prisionero?", "En asumir que puede saber lo que el verdugo sabe", "En el primer paso: suponer que el viernes es imposible", "En asumir que puede saber lo que el verdugo sabe", "La lógica no falló, la ejecución sí", "En no considerar el lunes");
        addPregunta(db, 5, "El Gato de Schrödinger: En este experimento mental, ¿qué principio fundamental de la mecánica cuántica se ilustra al afirmar que el gato está simultáneamente vivo y muerto hasta que se abre la caja?", "La superposición cuántica", "El entrelazamiento cuántico", "El principio de incertidumbre", "La superposición cuántica", "La dualidad onda-partícula");
        addPregunta(db, 5, "El Hotel de Hilbert: Un hotel con infinitas habitaciones (todas ocupadas) debe alojar a los pasajeros de un autobús con infinitos nuevos huéspedes. ¿Cómo lo logra el gerente?", "Mueve al huésped de la habitación n a la 2n, liberando las impares", "Pide a todos que se vayan", "Construye un nuevo piso infinito", "Mueve al huésped de la habitación n a la 2n, liberando las impares", "Dice que no hay sitio");
        addPregunta(db, 5, "La Nave de Teseo: Si una nave tiene todas sus partes reemplazadas una por una hasta que no queda ninguna pieza original, ¿sigue siendo la misma nave? Un filósofo recoge las piezas viejas y reconstruye con ellas la nave original. Ahora tienes dos naves. ¿Cuál es la 'verdadera' Nave de Teseo?", "Es una paradoja sobre la identidad sin respuesta única", "La nave con las piezas nuevas", "La nave reconstruida con las piezas viejas", "Es una paradoja sobre la identidad sin respuesta única", "Ninguna de las dos");
        addPregunta(db, 5, "El Problema de la Bella Durmiente: A Bella se le duerme el domingo. Se lanza una moneda. Si sale cara, se la despierta el lunes y se le pregunta '¿Cuál es tu creencia de que la moneda salió cara?'. Si sale cruz, se la despierta el lunes y el martes (borrando su memoria tras el lunes). ¿Cuál debería ser su respuesta cada vez que la despiertan?", "1/3", "1/2", "1/3", "2/3", "No puede saberlo");
        addPregunta(db, 5, "El acertijo de los sombreros (variación difícil): 100 lógicos son capturados por un supervillano. Les pondrá un sombrero rojo o azul. Cada uno verá los sombreros de los demás, pero no el suyo. Empezando por el de atrás, cada uno gritará 'rojo' o 'azul'. Si aciertan, viven. Si no, mueren. La noche anterior pactan una estrategia. ¿Cuál es la estrategia que garantiza la supervivencia de al menos 99 de ellos?", "El primero cuenta los sombreros rojos: si es par dice 'rojo', si es impar 'azul'. Los demás deducen.", "Todos gritan el color que más ven", "El primero describe el sombrero del segundo, el segundo el del tercero...", "El primero cuenta los sombreros rojos: si es par dice 'rojo', si es impar 'azul'. Los demás deducen.", "Es imposible salvar a más del 50%");
        addPregunta(db, 5, "El Problema de Monty Hall (contraintuitivo): Tras elegir una puerta (de tres), el presentador abre otra que tiene una cabra. Te ofrece cambiar. Es sabido que cambiar duplica tus probabilidades a 2/3. Ahora, imagina que el presentador, que no sabe dónde está el premio, abre una puerta al azar y CASUALMENTE revela una cabra. ¿Ahora cuál es tu probabilidad de ganar si cambias?", "1/2", "2/3", "1/3", "1/2", "Sigue siendo 1/3");
        addPregunta(db, 5, "Paradoja de la papa caliente: Pasas una 'papa caliente' que explota en 1 minuto. La pasas en 30s, el siguiente en 15s, el siguiente en 7.5s y así sucesivamente. La serie infinita de pases suma 60 segundos. ¿Quién tiene la papa cuando explota?", "Nadie, la cantidad de pases es infinita", "La última persona en tocarla", "La primera persona", "Nadie, la cantidad de pases es infinita", "Depende de la velocidad");
        addPregunta(db, 5, "Estás en una canoa en medio de un lago perfectamente circular. En la orilla hay un monstruo que corre 4 veces más rápido de lo que tú remas. El monstruo siempre corre por el camino más corto para interceptarte. ¿Es posible que escapes del lago sin que te atrape en la orilla?", "Sí, remando en una espiral logarítmica", "Sí, remando en línea recta hacia el punto opuesto", "Sí, remando en una espiral logarítmica", "No, es matemáticamente imposible", "Solo si el monstruo se cansa");
        addPregunta(db, 5, "El problema de los puentes de Königsberg dio origen a la teoría de grafos. Euler demostró que era imposible cruzar los 7 puentes una sola vez. ¿Cuál fue la condición clave que descubrió para que un grafo permita un 'camino euleriano' (recorrerlo sin repetir aristas)?", "Debe tener 0 o 2 vértices de grado impar", "Debe ser un grafo conexo", "No debe tener ciclos", "Debe tener 0 o 2 vértices de grado impar", "Todas las aristas deben tener el mismo peso");
        addPregunta(db, 5, "La hormiga en la cuerda elástica (1km de largo, se estira 1km/s, hormiga a 1cm/s). La solución paradójica es que la hormiga sí llega. ¿Por qué?", "Porque la porción de cuerda que ya ha recorrido también se estira, acercando proporcionalmente el final.", "Porque la velocidad de la hormiga es relativa a la cuerda", "Porque la porción de cuerda que ya ha recorrido también se estira, acercando proporcionalmente el final.", "La solución es una falacia, no llega", "Porque el tiempo se dilata para la hormiga");
        addPregunta(db, 5, "El argumento de la habitación china de John Searle es un experimento mental que desafía una famosa tesis en IA. ¿Qué tesis intenta refutar?", "La tesis de la IA Fuerte (una máquina puede 'entender' o ser consciente)", "La Ley de Moore", "La Singularidad Tecnológica", "La tesis de la IA Fuerte (una máquina puede 'entender' o ser consciente)", "El Test de Turing");
        addPregunta(db, 5, "Tienes un pastel cuadrado. Ocho amigos vienen a la fiesta, pero uno de ellos es un ladrón de pasteles conocido. Debes cortar el pastel en 8 porciones idénticas, pero con solo 3 cortes rectos. ¿Cómo lo haces?", "Dos cortes en cruz y un tercer corte horizontal por el medio", "Tres cortes paralelos", "Dos cortes en diagonal y uno horizontal", "Dos cortes en cruz y un tercer corte horizontal por el medio", "Es imposible");
        addPregunta(db, 5, "Estás en una habitación completamente a oscuras. Tienes una baraja de 52 cartas sobre la mesa. Te dicen que exactamente 13 de esas cartas están boca arriba. Tu tarea es dividir la baraja en dos montones de tal manera que cada montón tenga el mismo número de cartas boca arriba. ¿Cómo lo haces?", "Coges 13 cartas y les das la vuelta. Ese es tu segundo montón.", "Cuentas 26 cartas para hacer dos montones", "Coges 13 cartas y les das la vuelta. Ese es tu segundo montón.", "Es imposible sin ver", "Usas el tacto para sentir las cartas");
        addPregunta(db, 5, "Un hombre es encontrado muerto en una sauna, junto con un termo. No hay heridas. La autopsia revela que murió de causas naturales, pero el termo es la clave. ¿Qué contenía el termo que explica la situación?", "Nitrógeno líquido", "Agua hirviendo", "Un gas venenoso", "Nitrógeno líquido", "Nada, estaba vacío");
        addPregunta(db, 5, "Este es un haiku. 'Cinco-siete-cinco / Es el ritmo que se ve / La respuesta es tres'. ¿A qué se refiere 'tres'?", "Al número de líneas del haiku", "Al número de vocales en la última línea", "Al número de líneas del haiku", "Al resultado de 5+7+5", "Es una pista falsa");
        addPregunta(db, 5, "Se te presenta una caja que contiene el universo. No puedes abrirla. No puedes romperla. No puedes usar ninguna herramienta. ¿Cómo sabes lo que hay dentro?", "Ya estás dentro", "Por el peso", "Usando rayos X", "Ya estás dentro", "Es imposible saberlo");
        addPregunta(db, 5, "La Paradoja de Sorites (del montón): Si tienes un montón de 10.000 granos de arena y quitas un grano, sigue siendo un montón. Si repites el proceso, ¿en qué punto exacto deja de ser un montón?", "La paradoja expone la vaguedad del lenguaje; no hay un punto exacto.", "Cuando quedan menos de 100 granos.", "Cuando queda 1 grano.", "La paradoja expone la vaguedad del lenguaje; no hay un punto exacto.", "Nunca deja de ser un montón conceptualmente.");
        addPregunta(db, 5, "El Argumento de la Simulación de Nick Bostrom: Asumiendo que una civilización puede alcanzar la madurez tecnológica para crear simulaciones de ancestros, ¿cuál de estas tres proposiciones es la más probable que sea cierta?", "Casi todas las civilizaciones a nuestro nivel se extinguen antes de llegar a la madurez tecnológica.", "Casi ninguna civilización tecnológicamente madura desea ejecutar simulaciones de ancestros.", "Casi con toda seguridad vivimos en una simulación por ordenador.", "Es imposible saberlo, pero una de las tres debe serlo.", "Es imposible saberlo, pero una de las tres debe serlo.");
        addPregunta(db, 5, "La Paradoja de la Lotería: Es racional creer que tu boleto de lotería (1 en 10 millones) no ganará. Es racional creer lo mismo para cada boleto individual. Sin embargo, no es racional creer que NINGÚN boleto ganará, porque uno debe ganar. ¿Qué conflicto fundamental expone esta paradoja?", "El conflicto entre la justificabilidad de una creencia y la consistencia lógica del conjunto de creencias.", "La falacia del jugador.", "El conflicto entre la justificabilidad de una creencia y la consistencia lógica del conjunto de creencias.", "Un fallo en la teoría de la probabilidad.", "La irracionalidad de jugar a la lotería.");
        addPregunta(db, 5, "La Paradoja de la Flecha de Zenón: Una flecha en vuelo, en cualquier instante de tiempo, se encuentra en una posición exacta en el espacio. Si está en una posición, no se está moviendo. Si esto es cierto para todos los instantes, ¿cómo es posible el movimiento?", "El error es tratar el tiempo como una serie de puntos discretos en lugar de un continuo.", "La flecha nunca se mueve realmente.", "El error es tratar el tiempo como una serie de puntos discretos en lugar de un continuo.", "La observación afecta al estado de la flecha.", "El movimiento es una ilusión.");
        addPregunta(db, 5, "El Problema de los Niños Lodosos (Common Knowledge): 3 niños juegan y se manchan la frente de lodo. Cada uno ve el lodo en los demás, pero no en sí mismo. Su padre dice: 'Al menos uno de ustedes tiene lodo'. Luego pregunta repetidamente: '¿Sabes si tienes lodo?'. Tras dos rondas de 'No', en la tercera ronda, los 3 niños responden 'Sí' simultáneamente. ¿Por qué?", "Cada 'No' de los demás es información nueva que les permite eliminar posibilidades.", "Hacen trampa y se lo dicen entre ellos.", "Cada 'No' de los demás es información nueva que les permite eliminar posibilidades.", "Se dan cuenta al ver su reflejo.", "Es una suposición estadística.");
        addPregunta(db, 5, "El Problema del Vino Envenenado: Un rey tiene 1000 botellas de vino, pero una está envenenada y mata en 24 horas. Tiene 10 prisioneros prescindibles para probar el vino. ¿Cuál es el método más rápido para identificar la botella envenenada?", "Asignar a cada botella un número binario de 10 bits y hacer que cada prisionero beba de las botellas que tienen un '1' en su posición.", "Darle una botella a cada prisionero.", "Mezclar todas las botellas y darles a todos.", "Asignar a cada botella un número binario de 10 bits y hacer que cada prisionero beba de las botellas que tienen un '1' en su posición.", "Es imposible con solo 10 prisioneros.");
        addPregunta(db, 5, "El Cerebro en una Cubeta: Eres un cerebro en una cubeta, y todas tus percepciones son simuladas por un superordenador. ¿Qué argumento filosófico podrías usar para afirmar con certeza que existes, a pesar de la duda sobre la realidad externa?", "El 'Cogito, ergo sum' de Descartes (Pienso, luego existo).", "El argumento de la navaja de Ockham.", "El 'Cogito, ergo sum' de Descartes (Pienso, luego existo).", "El imperativo categórico de Kant.", "No hay ningún argumento posible.");
        addPregunta(db, 5, "La Paradoja de Goodman ('Grue'): Definimos 'Grue' como un objeto que es verde si se observa antes del año 2050, y azul si se observa después. Todas las esmeraldas que hemos visto hasta hoy son verdes, y también son 'grue'. ¿Qué problema fundamental de la ciencia y la inducción revela esta paradoja?", "Que la evidencia pasada no justifica de forma única una predicción futura sobre otra.", "Que los colores no son propiedades reales de los objetos.", "Que la evidencia pasada no justifica de forma única una predicción futura sobre otra.", "Que el lenguaje puede ser ambiguo.", "Que el tiempo es relativo.");
        addPregunta(db, 5, "El Teorema de Incompletitud de Gödel: En cualquier sistema axiomático consistente capaz de expresar la aritmética, ¿qué demostró Kurt Gödel que debe existir?", "Proposiciones verdaderas que son indemostrables dentro del propio sistema.", "Un algoritmo para encontrar todas las verdades.", "Una contradicción fundamental.", "Proposiciones verdaderas que son indemostrables dentro del propio sistema.", "Un número finito de axiomas.");
        addPregunta(db, 5, "Un hombre te presenta dos sobres, A y B. Te dice: 'Uno tiene el doble de dinero que el otro, pero no sabes cuál. Elige uno y ábrelo'. Abres el A y encuentras 100€. Ahora te ofrece cambiarlo por el B. Sabes que B puede tener 50€ o 200€. Tu ganancia esperada al cambiar es (0.5 * 50) + (0.5 * 200) = 125€. ¿Deberías cambiar siempre?", "Es una paradoja; la lógica falla al definir el 'estado inicial'. No hay ventaja real.", "Sí, siempre debes cambiar.", "No, nunca debes cambiar.", "Es una paradoja; la lógica falla al definir el 'estado inicial'. No hay ventaja real.", "Solo si confías en el hombre.");
        addPregunta(db, 5, "Un hombre es encontrado muerto en medio del desierto, con una mochila a la espalda. Está completamente vestido. No hay huellas alrededor, excepto las suyas. La causa de la muerte no es deshidratación ni calor. ¿Qué había en su mochila?", "Un paracaídas que no se abrió.", "Un traje de buzo.", "Un paracaídas que no se abrió.", "Un mapa estelar.", "Hielo seco.");
        addPregunta(db, 5, "Un hombre entra a un bar y pide un vaso de agua. El camarero, sin decir palabra, saca una escopeta y le apunta a la cara. El hombre parpadea, dice 'Gracias' y se va del bar, completamente satisfecho. ¿Qué estaba pasando?", "El hombre tenía hipo.", "El camarero lo confundió con un ladrón.", "El hombre tenía hipo.", "Era un bar clandestino y esa era la contraseña.", "Estaban rodando una película.");
        addPregunta(db, 5, "Estás en una habitación perfectamente sellada, sin puertas ni ventanas. En el centro, hay una mesa de madera maciza. ¿Cómo sales?", "Miras la mesa, ves lo que viste (a saw), coges la sierra, cortas la mesa por la mitad, juntas las dos mitades (two halves make a whole), y sales por el agujero (hole).", "Gritas hasta que alguien te oiga.", "Miras la mesa, ves lo que viste (a saw), coges la sierra, cortas la mesa por la mitad, juntas las dos mitades (two halves make a whole), y sales por el agujero (hole).", "Esperas a quedarte sin aire.", "Es imposible salir.");
        addPregunta(db, 5, "Dos hombres, uno grande y fuerte, el otro pequeño y débil, entran juntos a un bar. Piden exactamente la misma bebida. El hombre fuerte la bebe rápidamente y se queda bien. El hombre pequeño la bebe lentamente y muere envenenado. Todas las bebidas del bar estaban envenenadas. ¿Por qué sobrevivió el hombre fuerte?", "El veneno estaba en los cubitos de hielo; el hombre fuerte bebió antes de que se derritieran.", "El hombre fuerte era inmune al veneno.", "El veneno estaba en los cubitos de hielo; el hombre fuerte bebió antes de que se derritieran.", "El hombre pequeño tenía una alergia.", "Fue una coincidencia.");
        addPregunta(db, 5, "Un hombre vive en el piso 30 de un rascacielos. Cada día, toma el ascensor hasta la planta baja para ir a trabajar. Cuando vuelve, si llueve, toma el ascensor directamente hasta su piso. Si no llueve, sube hasta el piso 20 y sube los 10 restantes por las escaleras. ¿Por qué?", "El hombre es muy bajo y solo alcanza el botón del piso 20. Si llueve, usa su paraguas para pulsar el botón del 30.", "Para hacer ejercicio los días soleados.", "El hombre es muy bajo y solo alcanza el botón del piso 20. Si llueve, usa su paraguas para pulsar el botón del 30.", "El ascensor tiene una avería.", "Le gusta ver las vistas desde la escalera.");
        addPregunta(db, 5, "Una mujer tiene una cita en un restaurante de lujo. Pide delfín a la plancha. Le sirven el plato, da un bocado, sale corriendo del restaurante y se suicida. ¿Por qué?", "Había sobrevivido a un naufragio comiendo lo que creía era delfín, que en realidad era su marido. Al probar el delfín real, se dio cuenta de la verdad.", "Era alérgica al pescado.", "Había sobrevivido a un naufragio comiendo lo que creía era delfín, que en realidad era su marido. Al probar el delfín real, se dio cuenta de la verdad.", "El delfín estaba envenenado.", "Vio a un fantasma en el restaurante.");
        addPregunta(db, 5, "Cinco hombres van por un camino. Empieza a llover. Cuatro de ellos aceleran el paso. El quinto no hace ningún esfuerzo por ir más rápido y, sin embargo, es el único que no se moja. No tiene paraguas, sombrero ni nada que lo cubra. ¿Cómo es posible?", "El quinto hombre estaba en un ataúd, siendo llevado por los otros cuatro.", "El quinto hombre era impermeable.", "El quinto hombre estaba en un ataúd, siendo llevado por los otros cuatro.", "La lluvia era una ilusión.", "El quinto hombre corrió tan rápido que las gotas no le tocaron.");
        addPregunta(db, 5, "Un cuerpo yace en un campo. Cerca de él hay un paquete cerrado. No hay ninguna otra criatura a la vista. El hombre estaba perfectamente sano. ¿Cómo murió?", "Saltó de un avión, pero el paracaídas del paquete no se abrió.", "El paquete contenía una bomba.", "Saltó de un avión, pero el paracaídas del paquete no se abrió.", "Murió de miedo.", "Fue alcanzado por un rayo.");
        addPregunta(db, 5, "Un hombre ciego está solo en una isla desierta. Tiene dos pastillas azules y dos rojas. Debe tomar exactamente una roja y una azul para sobrevivir, o morirá. Si toma dos del mismo color, muere. Las pastillas son idénticas al tacto. ¿Cómo se las arregla para tomar la dosis correcta?", "Parte cada una de las cuatro pastillas por la mitad y toma una mitad de cada una.", "Se las toma al azar y confía en el 50% de probabilidad.", "Parte cada una de las cuatro pastillas por la mitad y toma una mitad de cada una.", "Espera a que llueva para disolverlas.", "Las huele.");
        addPregunta(db, 5, "Un famoso ladrón planea robar una tienda con un sistema de seguridad láser de última generación. La única forma de desactivarlo es introducir un código en un teclado. El ladrón no sabe el código, pero el día anterior vio a un empleado introducirlo. No vio los números, pero notó que el empleado tardaba más en pulsar el segundo y cuarto dígito. ¿Cuál es el código más probable?", "8125", "1234", "8125", "5678", "0000");
        addPregunta(db, 5, "Observa esta secuencia de números: 1, 11, 21, 1211, 111221, 312211, ... Esta es la secuencia 'Mira y Di'. ¿Qué número ocupa la décima posición en la secuencia?", "13211321322112", "11131221131211", "13211321322112", "31131122212221", "1113213211");
        addPregunta(db, 5, "Si intentaras escribir una frase en español que fuera perfectamente auto-referencial sobre el número de letras que contiene, ¿cuál de las siguientes sería correcta?", "'Esta oración tiene treinta y ocho letras.'", "'Esta frase contiene cuarenta y una letras.'", "'Esta oración tiene treinta y ocho letras.'", "'Esta misma frase posee cuarenta y cinco letras.'", "Ninguna es posible.");
        addPregunta(db, 5, "Imagina que tienes la habilidad de pausar el tiempo para todo el universo, excepto para ti. ¿Qué ley fundamental de la física haría que esta habilidad fuera inútil e inmediatamente peligrosa para ti en el momento en que la usaras?", "La luz (fotones) también se detendría, dejándote ciego y en completa oscuridad.", "La primera ley de la termodinámica.", "La ley de la gravedad.", "La luz (fotones) también se detendría, dejándote ciego y en completa oscuridad.", "La segunda ley de Newton (F=ma).");
        addPregunta(db, 5, "Un criptograma simple: 'ABC DEB FGDB'. Cada letra representa un dígito único (0-9). Si se sabe que D=5, ¿a qué es igual A+B+C?", "6", "8", "9", "6", "7");
        addPregunta(db, 5, "En topología, un donut y una taza de café son equivalentes (homeomórficos). ¿Qué objeto de la siguiente lista NO es topológicamente equivalente a los otros tres?", "Una esfera", "Un plato", "Una arandela", "Un anillo", "Una esfera");
        addPregunta(db, 5, "Estás en el juego final. Hay dos puertas, A y B. Una te da la libertad, la otra no. Hay dos guardianes robotizados. Uno está programado para decir siempre la verdad, el otro para mentir siempre. Puedes hacerles una sola pregunta a uno de ellos. La pregunta clásica es '¿Qué puerta me diría el otro guardián que es la correcta?'. Pero, ¿qué pregunta ÚNICA y diferente podrías hacer para descubrir la puerta correcta?", "'¿A qué puerta me llevaría una respuesta veraz a la pregunta '¿Es la puerta A la correcta?'?'", "'¿Eres el guardián de la verdad?'", "'¿A qué puerta me llevaría una respuesta veraz a la pregunta '¿Es la puerta A la correcta?'?'", "'¿Son ambas puertas incorrectas?'", "Cualquier pregunta sobre el color del cielo.");
        addPregunta(db, 5, "La 'Navaja de Ockham' es un principio filosófico que establece que 'las entidades no deben multiplicarse innecesariamente'. En la resolución de problemas, ¿qué significa esto?", "La explicación más simple que se ajusta a los hechos suele ser la correcta.", "Siempre debes buscar la solución más compleja.", "La explicación más simple que se ajusta a los hechos suele ser la correcta.", "Nunca confíes en una solución con más de tres variables.", "La verdad no existe.");
        addPregunta(db, 5, "Un hombre de negocios compra cajas de puros de 10 gramos cada uno. Tiene 10 cajas, pero le avisan de que una de ellas contiene puros defectuosos que pesan 9 gramos cada uno. Tiene una báscula digital de precisión. ¿Cuál es el número MÍNIMO de pesadas que necesita para identificar la caja defectuosa?", "1", "2", "3", "1", "10");
        addPregunta(db, 5, "Este es el último acertijo. Es una prueba de auto-referencia y lógica. Solo una de las siguientes afirmaciones puede ser verdadera en el contexto de este test. ¿Cuál es?", "La respuesta a esta pregunta es la opción A.", "Exactamente dos de estas afirmaciones son falsas.", "Todas las demás opciones son falsas.", "La respuesta a esta pregunta es la opción E.", "Todas las demás opciones son falsas.");
        addPregunta(db, 5, "Si 'A' es la respuesta a esta pregunta, ¿cuál es la pregunta a la que 'A' es la respuesta?", "Esta misma pregunta.", "Una pregunta sobre la nada.", "Esta misma pregunta.", "Una pregunta sin respuesta.", "La pregunta sobre el sentido de la vida.");
    }

    private void addPregunta(SQLiteDatabase db, int nivel, String pregunta, String correcta, String op1, String op2, String op3, String op4) {
        ContentValues values = new ContentValues();
        values.put(KEY_NIVEL, nivel);
        values.put(KEY_PREGUNTA, pregunta);
        values.put(KEY_CORRECTA, correcta);
        values.put(KEY_OPCION1, op1);
        values.put(KEY_OPCION2, op2);
        values.put(KEY_OPCION3, op3);
        values.put(KEY_OPCION4, op4);
        db.insert(TABLE_PREGUNTAS, null, values);
    }
    public List<Pregunta> getPreguntasAleatoriasPorNivel(int nivel, int cantidad) {
        List<Pregunta> listaPreguntas = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = null;

        try {
            //Ordenamos de forma aleatoria con "RANDOM()"
            String orderBy = "RANDOM()";
            //imitamos el número de resultados con "LIMIT"
            String limit = String.valueOf(cantidad);

            // Cláusula WHERE para filtrar por nivel
            String selection = KEY_NIVEL + " = ?";
            String[] selectionArgs = { String.valueOf(nivel) };

            cursor = db.query(
                    TABLE_PREGUNTAS,
                    null,         // Todas las columnas
                    selection,       // Cláusula WHERE
                    selectionArgs,   // Argumentos del WHERE
                    null,            // no group by
                    null,            // no having
                    orderBy,         // La cláusula ORDER BY aleatoria
                    limit            // La cláusula LIMIT
            );

            // El resto del código es igual: procesar el cursor
            if (cursor != null && cursor.moveToFirst()) {
                do {
                    int id = cursor.getInt(cursor.getColumnIndexOrThrow(KEY_ID));
                    String textoPregunta = cursor.getString(cursor.getColumnIndexOrThrow(KEY_PREGUNTA));
                    String correcta = cursor.getString(cursor.getColumnIndexOrThrow(KEY_CORRECTA));

                    List<String> opciones = new ArrayList<>();
                    opciones.add(cursor.getString(cursor.getColumnIndexOrThrow(KEY_OPCION1)));
                    opciones.add(cursor.getString(cursor.getColumnIndexOrThrow(KEY_OPCION2)));
                    opciones.add(cursor.getString(cursor.getColumnIndexOrThrow(KEY_OPCION3)));
                    opciones.add(cursor.getString(cursor.getColumnIndexOrThrow(KEY_OPCION4)));

                    Pregunta pregunta = new Pregunta(id, textoPregunta, correcta, opciones);
                    listaPreguntas.add(pregunta);

                } while (cursor.moveToNext());
            }
        } catch (Exception e) {
            Log.e("DBHelper", "Error al obtener preguntas aleatorias", e);
        } finally {
            if (cursor != null) {
                cursor.close();
            }
        }

        return listaPreguntas;
    }
}
