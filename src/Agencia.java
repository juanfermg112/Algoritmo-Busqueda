import java.util.ArrayList;

public class Agencia {
    private ArrayList<Paquete> lista;

    public Agencia(){
        lista=new ArrayList<>();
    }

    public boolean agregar(Paquete p){
        if(lista.isEmpty()){
            lista.add(p);
            return true;
        } else {
            if(p.getNumTrack() > lista.getLast().getNumTrack()){
                lista.add(p);
                return true;
            }
            return false;
        }
    }

    public int buscarBinario(int numero){
        if (numero<lista.getFirst().getNumTrack()|| numero>lista.getLast().getNumTrack())
            return -1;
        int inf=0;
        int sup=lista.size()-1;
        int centro=-1;

        while (inf<=sup){
            centro=(inf+sup)/2;
            int aux=lista.get(centro).getNumTrack();
            if (aux==numero){
                return centro;
            } else if (numero<aux) {
                sup=centro-1;
            } else {
                inf=centro+1;
            }
        }
        return -1;
    }

    public Paquete getValor(int indice) throws Exception {
        if (indice<0 || indice>=lista.size()){
            throw new Exception("Indice fuera de rango");
        }
        return lista.get(indice);
    }

    public String listar(){
        StringBuilder sb = new StringBuilder();
        for (Paquete p : lista){
            sb.append(p.toString());
        }
        return sb.toString().length()!=0? sb.toString() : "No hay elementos";
    }



}
