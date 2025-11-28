import java.io.FileNotFoundException;
import java.io.IOException;

public class Main {
    public static void main (String [ ] aStrings) throws FileNotFoundException, IOException{
        Grafo g = new Grafo();
       g.carregarVertice("vertice.csv");
       g.cerregarAresta("aresta.csv");
        for (String v : g.getAdjcencia().keySet()){
            System.out.println(v + "-->");
            for (Aresta a : g.getAdjcencia().get(v)) {
                System.out.print("[" + a.getDestino() + " | Perigo:" + a.getPerigo() + " Distancia:" + a.getDistancia() + "] ");
            }
            System.out.println();
        }

    }
}
