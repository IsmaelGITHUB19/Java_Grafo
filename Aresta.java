public class Aresta {
    private String origem;
    private String destino;
    private int perigo;
    private int distancia;

    public Aresta(String origem, String destino, int perigo, int distancia){
        this.destino = destino;
        this.origem = origem;
        this.perigo = perigo;
        this.distancia = distancia;

    }
    public String getOrigem(){
        return origem;
    }
    public String getDestino(){
        return destino;
    }
    public int getPerigo(){
        return perigo;
    }
    public int getDistancia(){
        return distancia;
    }
}
