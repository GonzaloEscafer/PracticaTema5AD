import java.util.Set;

class Viaje {
    private String nombreViaje;
    private String origen;
    private String destino;
    private Tren tren;
    private Set<Pasajero> pasajeros;

    public Viaje(String nombreViaje, String origen, String destino, Tren tren, Set<Pasajero> pasajeros) {
        this.nombreViaje = nombreViaje;
        this.origen = origen;
        this.destino = destino;
        this.tren = tren;
        this.pasajeros = pasajeros;
    }
    @Override
    public String toString() {
        return "Viaje [nombreViaje=" + nombreViaje + 
               ", \norigen=" + origen + ", destino=" + destino + 
               ", \ntren=" + tren + 
               ", \npasajeros=" + pasajeros + "]";
    }
}
