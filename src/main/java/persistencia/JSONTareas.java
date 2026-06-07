package persistencia;

import estructuras.Cola;
import estructuras.NodoCola;
import modelo.Tarea;
import org.json.JSONArray;
import org.json.JSONObject;

import java.text.SimpleDateFormat;
import java.util.Date;

public class JSONTareas {

    private static final String RUTA = "src/main/resources/tareas.json";
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");

    public static Cola cargarTareas() {

        Cola cola = new Cola();
        String contenido = JSONReader.leerArchivo(RUTA);

        if (contenido.isEmpty())
            return cola;

        JSONArray arr = new JSONArray(contenido);

        for (int i = 0; i < arr.length(); i++) {

            JSONObject obj = arr.getJSONObject(i);

            try {

                Date fecha = sdf.parse(obj.getString("fechaCreacion"));

                Tarea t = new Tarea(
                        obj.getInt("idTarea"),
                        obj.getInt("idPedido"),
                        obj.getString("descripcion"),
                        fecha,
                        obj.getString("estado")
                );

                cola.encolar(t);

            } catch (Exception e) {
                e.printStackTrace();
            }
        }

        return cola;
    }

    public static void guardarTareas(Cola cola) {

        JSONArray arr = new JSONArray();

        NodoCola actual = cola.getFrente();

        while (actual != null) {

            Tarea t = actual.tarea;

            JSONObject obj = new JSONObject();
            obj.put("idTarea", t.getIdTarea());
            obj.put("idPedido", t.getIdPedido());
            obj.put("descripcion", t.getDescripcion());
            obj.put("fechaCreacion", sdf.format(t.getFecha()));
            obj.put("estado", t.getEstado());

            arr.put(obj);
            actual = actual.siguiente;
        }

        JSONWriter.escribirArchivo(RUTA, arr.toString(4));
    }
}
