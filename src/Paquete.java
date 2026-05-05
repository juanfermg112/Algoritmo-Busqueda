public class Paquete {
    private int numTrack;
    private float peso;
    private String origen;
    private String destino;
    private String destinatario;
    private String estado;

    public Paquete(int numTrack, float peso,  String origen, String destino, String destinatario) {
        this.destinatario = destinatario;
        this.destino = destino;
        this.numTrack = numTrack;
        this.origen = origen;
        this.peso = peso;
        estado="Registrado";
    }

    public int getNumTrack() {
        return numTrack;
    }

    @Override
    public String toString() {
        return "Paquete" +
                "destinatario='" + destinatario  +
                ", numTrack=" + numTrack +
                ", peso=" + peso +
                ", origen=" + origen +
                ", destino=" + destino +
                ", estado=" + estado + "\n" ;
    }
}
