
class Tripulacion {
    private String nombreTripulacion;
    private String cargo;

    public Tripulacion(String nombreTripulacion, String cargo) {
        this.nombreTripulacion = nombreTripulacion;
        this.cargo = cargo;
    }
    @Override
    public String toString() {
        return "\n    Tripulacion [nombreTripulacion=" + nombreTripulacion + ", cargo=" + cargo + "]";
    }
}
