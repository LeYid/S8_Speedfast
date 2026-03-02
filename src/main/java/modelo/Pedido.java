
package modelo;

/**
 * Clase abstracta Pedido
 * Define la estructura base de todos los pedidos
 */
public class Pedido {

    private int id;
    private String direccion;
    private double distancia;
    private String tipo;
    private String estado;
    
    public Pedido() { 
    }

    public Pedido(int id, String direccion, double distancia, String tipo, String estado) {
        this.id = id;
        this.direccion = direccion;
        this.distancia = distancia;
        this.tipo = tipo;
        this.estado = estado;
    }

    public Pedido(String direccion, double distancia, String tipo, String estado) {
        this.direccion = direccion;
        this.distancia = distancia;
        this.tipo = tipo;
        this.estado = estado;
    }
    
    public int getId() { 
        return id; 
    }
    public void setId(int id) { 
        this.id = id; 
    }

    public String getDireccion() {
        return direccion;
    }

    public void setDireccion(String direccion) {
        this.direccion = direccion;
    }

    public double getDistancia() {
        return distancia;
    }

    public void setDistancia(double distancia) {
        this.distancia = distancia;
    }

    public String getTipo() {
        return tipo;
    }

    public void setTipo(String tipo) {
        this.tipo = tipo;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        this.estado = estado;
    }
    
}
    
