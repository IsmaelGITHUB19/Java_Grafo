import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.IOException;
import java.util.*;
public class Grafo {

    private Map<String, List<Aresta>> adj = new HashMap<>();
    
    public void carregarVertice(String arquivoVertice ) throws FileNotFoundException, IOException{
        try (BufferedReader br = new BufferedReader(new FileReader(arquivoVertice))){
            br.readLine();
            String vertice;
            while ((vertice = br.readLine())!= null ){
                vertice = vertice.trim();
                if (!vertice.isEmpty()){
                    recebeVertice(vertice);
                }
            }

        }
    }

    public void cerregarAresta(String arquivoAresta) throws FileNotFoundException, IOException{
        try(BufferedReader br = new BufferedReader(new FileReader(arquivoAresta))){
            br.readLine();
            String aresta;
            while((aresta = br.readLine()) != null){
                String [] dados = aresta.split(",");
                String origem = dados[0];
                String destino = dados[1];
                int perigo = Integer.parseInt(dados[2].trim());
                int distancia = Integer.parseInt(dados[3].trim());

                if(!aresta.isEmpty()){
                    recebeAresta(origem, destino, perigo, distancia);
                }
            }
        }
    }
    public void recebeVertice(String nome){
        adj.putIfAbsent(nome, new ArrayList<>());
    }
    public void recebeAresta(String origem, String destino,int perigo, int distancia ){
        adj.get(origem).add(new Aresta(origem, destino,perigo,distancia));
    }
    public Map<String, List<Aresta>> getAdjcencia(){
        return adj;
     }
}
