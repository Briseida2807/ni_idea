public class Alumno {
    private String numeroControl;
    private String nombre;

    // Constructor vacío
    public Alumno(int par, String user1, String pass123, String nC001, String briseida) {
    }

    // Constructor con parámetros
    public Alumno(String numeroControl, String nombre) {
        this.numeroControl = numeroControl;
        this.nombre = nombre;
    }

    // Getter y Setter de numeroControl
    public String getNumeroControl() {
        return numeroControl;
    }

    public void setNumeroControl(String numeroControl) {
        this.numeroControl = numeroControl;
    }

    // Getter y Setter de nombre
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    // Método toString para imprimir datos del alumno
    @Override
    public String toString() {
        return "Alumno{" +
                "numeroControl='" + numeroControl + '\'' +
                ", nombre='" + nombre + '\'' +
                '}';
    }






}