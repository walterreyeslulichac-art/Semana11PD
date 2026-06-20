public abstract class Cafe implements Bebida  {

    String descripcion = "Bebida desconocida";

    public String getDescripcion() {
        return descripcion;
    }
    public abstract double costo();
}

