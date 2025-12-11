import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Grafo {
    private Map<String, List<String>> vertices;

    public Grafo() {
        vertices = new HashMap<>();
    }
    public void agregarVertice(String vertice){
        vertices.putIfAbsent(vertice, new ArrayList<>());
    }

    public void agregarArista(String a1, String a2){
        vertices.get(a1).add(a2);
        vertices.get(a2).add(a1);
    }

    public List<String> obtenerAdiancete(String v){
        return vertices.get(v);
    }

    public void imprimir(){
        for (String vertice: vertices.keySet()){
            System.out.print(vertice + "-> ");
            for (String adVertice : vertices.get(vertice)){
                System.out.print(adVertice + " ");
            }
            System.out.println();
        }
    }

    public static void main(String[] args) {
        Grafo grafo = new Grafo();
        grafo.agregarVertice("A");
        grafo.agregarVertice("T");
        grafo.agregarVertice("X");
        grafo.agregarVertice("Z");
        grafo.agregarArista("A", "T");
        grafo.agregarArista("A", "X");
        grafo.agregarArista("A", "Z");
        grafo.agregarArista("X", "Z");
        grafo.agregarArista("T", "X");
        grafo.imprimir();
    }

}
