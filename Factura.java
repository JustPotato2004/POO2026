

public class Factura {
    private String descProducto;
    private int noPieza;
    private float precioUnitario;
    private int cantidad;

    public Factura(String descProducto, int noPieza, float precioUnitario, int cantidad) {
        this.descProducto = descProducto;
        this.noPieza = noPieza;
        this.precioUnitario = precioUnitario;
        this.cantidad = cantidad;
    }

    public String getDescProducto() {
        return descProducto;
    }

    public void setDescProducto(String descProducto) {
        this.descProducto = descProducto;
    }

    public int getNoPieza() {
        return noPieza;
    }

    public void setNoPieza(int noPieza) {
        this.noPieza = noPieza;
    }

    public float getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(float precioUnitario) {
        this.precioUnitario = precioUnitario;
    }

    public int getCantidad() {
        return cantidad;
    }

    public void setCantidad(int cantidad) {
        this.cantidad = cantidad;
    }

    public float calcularPrecioTotal(){
        return cantidad * precioUnitario;
    }
    

}
