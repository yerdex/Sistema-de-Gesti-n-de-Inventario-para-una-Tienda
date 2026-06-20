/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mostrador;

/**
 *
 * @author Yeremi
 */
public class ProductoAlimento extends Producto{
    private double pesoKg;
    private boolean tieneMarca;
    private String nom_marca;

    public ProductoAlimento(int codigo, String nombreProducto, double precio, double cantidad,double pesoKg, boolean tieneMarca, String nom_marca) {
        super(codigo, nombreProducto, precio, cantidad);
        setPesoKg(pesoKg);
        setTieneMarca(tieneMarca);
        setNom_marca(nom_marca);
        
    }

    public double getPesoKg() {
        return pesoKg;
    }

    public void setPesoKg(double pesoKg) {
        this.pesoKg = pesoKg;
    }

    public boolean isTieneMarca() {
        return tieneMarca;
    }

    public void setTieneMarca(boolean tieneMarca) {
        this.tieneMarca = tieneMarca;
    }

    public String getNom_marca() {
        return nom_marca;
    }

    public void setNom_marca(String nom_marca) {
        this.nom_marca = nom_marca;
    }
    @Override
    public double precioFinal() {
        return (getPrecio()* pesoKg )* 1.18;//(precio * peso * igv)
    }
    
    @Override
    public String getTipoProducto() {
        return "P. Alimento";
    }
    
    @Override
    public void mostrarInformacion() {
        System.out.println("Peso: " + pesoKg);
        System.out.println("Marca: " + nom_marca);
    }
}
