public class FJMP extends Usuario {
    private String nombre;
    private String correo;
    private String departamento;

    // Constructor
    public FJMP(int idUsuario, String username, String password, String nombre, String correo, String departamento) {
        super(idUsuario, username, password);
        this.nombre = nombre;
        this.correo = correo;
        this.departamento = departamento;
    }

    // Getters y Setters
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }

    public String getCorreo() { return correo; }
    public void setCorreo(String correo) { this.correo = correo; }

    public String getDepartamento() { return departamento; }
    public void setDepartamento(String departamento) { this.departamento = departamento; }
}
