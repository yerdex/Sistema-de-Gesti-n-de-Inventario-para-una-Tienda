/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package mostrador;

/**
 *
 * @author Yeremi
 */
public class ProductoElectronico extends Producto{
    private String marca;
    private String modelo;
    private boolean garantia;

    public ProductoElectronico(int codigo, String nombreProducto, double precio, double cantidad,String marca, String modelo, boolean garantia) {
        super(codigo, nombreProducto, precio, cantidad);
        setMarca(marca);
        setModelo(modelo);
        this.garantia = garantia;
    }

    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }
    public boolean isGarantia() {
        return garantia;
    }

    public void setGarantia(boolean garantia) {
        this.garantia = garantia;
    }
    
    // Override 
    @Override
    public double precioFinal() {
        return getPrecio() * 1.18;//(IGV)
    }

    @Override
    public String getTipoProducto() {
        return "P. Electronico";
    }

    @Override
    public void mostrarInformacion() {
        
        String infoConexion = (getProductoObsequio() !=null)
                ?"Cod." + getProductoObsequio().getCodigo() : "Sin Obsequio";
        
        System.out.printf("%-6d | %-22s | %-14s | %-10.2f | %-8.2f | %-12s | %-10s%n",
    getCodigo(),getNombreProducto(),getTipoProducto(),precioFinal(),getCantidad(),getEstado(),infoConexion);
    }
}
