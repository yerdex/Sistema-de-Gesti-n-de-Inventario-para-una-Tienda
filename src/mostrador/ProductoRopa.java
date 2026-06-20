/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mostrador;

/**
 *
 * @author Yeremi
 */
public class ProductoRopa extends Producto{
    private String talla;
    private String color;
    private boolean tieneMarca;
    private String nomMarca;

    public ProductoRopa(int codigo, String nombreProducto, double precio, double cantidad,String talla, String color, boolean tieneMarca, String nomMarca) {
        super(codigo, nombreProducto, precio, cantidad);
        setTalla(talla);
        setColor(color);
        setTieneMarca(tieneMarca);
        setNomMarca(nomMarca);
    }

    public String getTalla() {
        return talla;
    }

    public void setTalla(String talla) {
        this.talla = talla;
    }

    public String getColor() {
        return color;
    }

    public void setColor(String color) {
        this.color = color;
    }

    public boolean isTieneMarca() {
        return tieneMarca;
    }

    public void setTieneMarca(boolean tieneMarca) {
        this.tieneMarca = tieneMarca;
    }

    public String getNomMarca() {
        return nomMarca;
    }

    public void setNomMarca(String nomMarca) {
        this.nomMarca = nomMarca;
    }
    
    @Override
    public String getTipoProducto(){
        return "Ropa";
    }
    
    @Override
    public double precioFinal() {
        return getPrecio() * 1.18;
    }
    
    @Override
    public void mostrarInformacion() {
        System.out.println("Talla: " + talla);
        System.out.println("Color: " + color);
        System.out.println("Marca: " + nomMarca);
    }
}
