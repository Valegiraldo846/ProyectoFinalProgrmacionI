package uniquindio.edu.co.gimnasiouq.model;

public class Usuario {

    private String nombre;
    private String identificacion;
    private int edad;
    private String telefono;
    private Membresia membresia;
    String contrasena;


    public Usuario() {
    }

    public Usuario(String nombre, String identificacion, String telefono, int edad) {
        this.nombre = nombre;
        this.identificacion = identificacion;
        this.telefono = telefono;
        this.edad = edad;


    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getIdentificacion() {
        return identificacion;
    }

    public void setIdentificacion(String identificacion) {
        this.identificacion = identificacion;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public String getTelefono() {
        return telefono;
    }

    public void setTelefono(String telefono) {
        this.telefono = telefono;
    }

    public Membresia getMembresia() {
        return membresia;
    }

    public void setMembresia(Membresia membresia) {
        this.membresia = membresia;
    }

    public String getContrasena() {
        return contrasena;
    }

    public void setContrasena(String contrasena) {
        this.contrasena = contrasena;
    }

    @Override
    public String toString() {
        return "Usuario{" +
                "nombre='" + nombre + '\'' +
                ", identificacion='" + identificacion + '\'' +
                ", edad=" + edad +
                ", telefono='" + telefono + '\'' +
                ", membresia=" + membresia +
                '}';
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Usuario usuario = (Usuario) o;
        return identificacion.equals(usuario.identificacion);
    }

    @Override
    public int hashCode() {
        return identificacion.hashCode();
    }
}





