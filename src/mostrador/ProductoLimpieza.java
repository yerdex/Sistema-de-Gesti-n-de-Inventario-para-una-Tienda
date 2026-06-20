/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mostrador;

/**
 *
 * @author Yeremi
 */
public class ProductoLimpieza extends Producto{
    private String marca;
    private double cantidadContenido;
    private String unidadMedida;

    public ProductoLimpieza(int codigo, String nombreProducto, double precio, double cantidad,String marca, double cantidadContenido, String unidadMedida) {
        super(codigo, nombreProducto, precio, cantidad);
        setMarca(marca);
        setCantidadContenido(cantidadContenido);
        setUnidadMedida(unidadMedida);
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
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
    
    public double precioFinal(){
        return getPrecio()*1.18;
    }
    
    public String getTipoProducto(){
        return "P. Limpieza";
    }
    
     @Override
    public void mostrarInformacion() {
        System.out.println("Marca: " + marca);
        System.out.println("Contenido: " + cantidadContenido + " " + unidadMedida);
    }
}
