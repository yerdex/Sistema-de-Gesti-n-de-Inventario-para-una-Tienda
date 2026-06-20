/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mostrador;

/**
 *
 * @author Yeremi
 */
public class ProductoHigienePersonal extends Producto{
    private String marca;
    private boolean Tiene_fragancia;
    private double cantidadContenido;
    private String unidadMedida;

    public ProductoHigienePersonal( int codigo, String nombreProducto, double precio, double cantidad, String marca, String fragancia, double cantidadContenido, String unidadMedida) {
        super(codigo, nombreProducto, precio, cantidad);
        setMarca(marca);
        this.Tiene_fragancia = Tiene_fragancia;
        setCantidadContenido(cantidadContenido);
        setUnidadMedida(unidadMedida);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public boolean isTiene_fragancia() {
        return Tiene_fragancia;
    }

    public void setTiene_fragancia(boolean Tiene_fragancia) {
        this.Tiene_fragancia = Tiene_fragancia;
    }

    public double getCantidadContenido() {
        return cantidadContenido;
    }

    public void setCantidadContenido(double cantidadContenido) {
        this.cantidadContenido = cantidadContenido;
    }

    public String getUnidadMedida() {
        return unidadMedida;
    }

    public void setUnidadMedida(String unidadMedida) {
        this.unidadMedida = unidadMedida;
    }
    
    public String getTipoProducto(){
        return "P. Higiene Personal";
    }
    
    public double precioFinal(){
        return getPrecio() * 1.18;
    }
    
     @Override
    public void mostrarInformacion() {
        System.out.println("Marca: " + marca);
        System.out.println("Fragancia: " + (Tiene_fragancia ? "Si" : "No"));
        
    }
}
