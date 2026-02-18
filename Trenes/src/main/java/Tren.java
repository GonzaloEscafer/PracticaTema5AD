import java.util.List;

class Tren {
    private String modelo;
    private int numeroAsientosTren;
    private List<Tripulacion> tripulacion;

    public Tren(String modelo, int numeroAsientosTren, List<Tripulacion> tripulacion) {
        this.modelo = modelo;
        this.numeroAsientosTren = numeroAsientosTren;
        this.tripulacion = tripulacion;
    }
    @Override
    public String toString() {
        return "Tren [modelo=" + modelo + ", numeroAsientosTren=" + numeroAsientosTren + 
               ", \ntripulacion=" + tripulacion + "]";
    }
}
