import java.util.Date;

public class Portafolio {
    private int idPortafolio;
    private Date fechaCreacion;
    private String descripcion;

    // Constructor
    public Portafolio(int idPortafolio, Date fechaCreacion, String descripcion) {
        this.idPortafolio = idPortafolio;
        this.fechaCreacion = fechaCreacion;
        this.descripcion = descripcion;
    }

    // Getters y Setters
    public int getIdPortafolio() { return idPortafolio; }
    public void setIdPortafolio(int idPortafolio) { this.idPortafolio = idPortafolio; }

    public Date getFechaCreacion() { return fechaCreacion; }
    public void setFechaCreacion(Date fechaCreacion) { this.fechaCreacion = fechaCreacion; }

    public String getDescripcion() { return descripcion; }
    public void setDescripcion(String descripcion) { this.descripcion = descripcion; }
}
