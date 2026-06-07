package persistencia;

import java.text.SimpleDateFormat;
import estructuras.ListaEnlazadaSimple;
import estructuras.NodoSimple;
import modelo.Pedido;
import org.json.JSONArray;
import org.json.JSONObject;
import java.util.Date;

public class JSONPedidos {

    private static final String RUTA = "src/main/resources/pedidos.json";
    private static final SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
    
    public static ListaEnlazadaSimple cargar() {//nueva lista, agregan pedidos.
        ListaEnlazadaSimple lista = new ListaEnlazadaSimple();
        try {
            String contenido = JSONReader.leerArchivo(RUTA);
            if (contenido.isEmpty()) {
                return lista;
            }
            //convierte
            JSONArray arr = new JSONArray(contenido);
            for (int i = 0; i < arr.length(); i++) {
                JSONObject obj = arr.getJSONObject(i);
                
                //Lee
                int id = obj.getInt("id");
                String fechaTexto = obj.getString("fecha");
                Date fecha = sdf.parse(fechaTexto);
                String cliente = obj.getString("cliente");
                String estado = obj.getString("estado");
                
                Pedido p = new Pedido(
                        id,
                        fecha,
                        cliente,
                        estado
                );
                lista.insertarFinal(p);
            }
        } catch (Exception e) {
            System.out.println("Error al cargar pedidos.json: " + e.getMessage());
        }
        return lista;
    }
    
    
    
    public static void guardar(ListaEnlazadaSimple lista) {

        JSONArray arr = new JSONArray();
        NodoSimple cursor = lista.getCabeza();

        while (cursor != null) {

            Pedido p = cursor.pedido;

            JSONObject obj = new JSONObject();
            obj.put("id", p.getId());
            obj.put("fecha", sdf.format(p.getFecha()));  
            obj.put("cliente", p.getCliente());
            obj.put("estado", p.getEstado());
            arr.put(obj);
            cursor = cursor.siguiente;
        }
        try {
            JSONWriter.escribirArchivo(RUTA, arr.toString(4));
        } catch (Exception e) {
            System.out.println("Error al guardar pedidos.json: " + e.getMessage());
        }
    }
}
