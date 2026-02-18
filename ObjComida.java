public class ObjComida {

    private int TipoComida;
    private int Cantidad;
    private Double PrecioFinal;
    private Double PrecioUnitario;
    private String Tamaño;
    //creamos constructores
    public ObjComida() {
    }
    public ObjComida(int tipoComida, int cantidad, Double precioFinal, Double precioUnitario, String tamaño) {
        TipoComida = tipoComida;
        Cantidad = cantidad;
        PrecioFinal = precioFinal;
        PrecioUnitario = precioUnitario;
        
        Tamaño = tamaño;
    }
    public int getTipoComida() {
        return TipoComida;
    }
    public void setTipoComida(int tipoComida) {
        TipoComida = tipoComida;
    }
    public int getCantidad() {
        return Cantidad;
    }
    public void setCantidad(int cantidad) {
        Cantidad = cantidad;
    }
    public Double getPrecioFinal() {
        return PrecioFinal;
    }
    public void setPrecioFinal(Double precioFinal) {
        PrecioFinal = precioFinal;
    }
    public Double getPrecioUnitario() {
        return PrecioUnitario;
    }
    public void setPrecioUnitario(Double precioUnitario) {
        PrecioUnitario = precioUnitario;
    }
   
    public String getTamaño() {
        return Tamaño;
    }
    public void setTamaño(String tamaño) {
        Tamaño = tamaño;
    }
   
    
}