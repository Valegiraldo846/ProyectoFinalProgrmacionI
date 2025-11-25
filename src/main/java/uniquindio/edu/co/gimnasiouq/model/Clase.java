package uniquindio.edu.co.gimnasiouq.model;

import java.util.ArrayList;

public class Clase {

    private String nombre;
    private TipoClase tipo;
    private String horario;
    private int cupoMaximo;
    private Entrenador entrenador;
    private ArrayList<Usuario> inscritos = new ArrayList();

    public Clase() {
    }

    public Clase(String nombre, TipoClase tipo, String horario, int cupoMaximo, Entrenador entrenador) {
        this.nombre = nombre;
        this.tipo = tipo;
        this.horario = horario;
        this.cupoMaximo = cupoMaximo;
        this.entrenador = entrenador;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public TipoClase getTipo() {
        return tipo;
    }

    public void setTipo(TipoClase tipo) {
        this.tipo = tipo;
    }

    public String getHorario() {
        return horario;
    }

    public void setHorario(String horario) {
        this.horario = horario;
    }

    public int getCupoMaximo() {
        return cupoMaximo;
    }

    public void setCupoMaximo(int cupoMaximo) {
        this.cupoMaximo = cupoMaximo;
    }

    public Entrenador getEntrenador() {
        return entrenador;
    }

    public void setEntrenador(Entrenador entrenador) {
        this.entrenador = entrenador;
    }

    public ArrayList<Usuario> getInscritos() {
        return inscritos;
    }

    public void setInscritos(ArrayList<Usuario> inscritos) {
        this.inscritos = inscritos;
    }

    public boolean agregarUsuario(Usuario usuario) {
        if (inscritos.contains(usuario)) {
            return false; // Ya inscrito
        }

        if(cupoMaximo==0){
            return false;
        }
        inscritos.add(usuario);
        cupoMaximo--;
        return true;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;

        Clase clase = (Clase) o;
        return nombre.equals(clase.nombre);
    }

    @Override
    public int hashCode() {
        return nombre.hashCode();
    }
}
