package uniquindio.edu.co.gimnasiouq.model;

import java.time.LocalDate;
import java.util.ArrayList;

public class Gimnasio {

    public Gimnasio() {
        inicializarDatos();
    }

    private ArrayList<Estudiante> estudiantes = new ArrayList();
    private ArrayList<TrabajadorUQ> trabajadores = new ArrayList();
    private ArrayList<Externo> externos = new ArrayList();
    private ArrayList<Usuario> usuarios = new ArrayList();
    private ArrayList<Entrenador> entrenadores = new ArrayList();
    private ArrayList<Clase> clases = new ArrayList();

    public ArrayList<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(ArrayList<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    public ArrayList<TrabajadorUQ> getTrabajadores() {
        return trabajadores;
    }

    public void setTrabajadores(ArrayList<TrabajadorUQ> trabajadores) {
        this.trabajadores = trabajadores;
    }

    public ArrayList<Externo> getExternos() {
        return externos;
    }

    public void setExternos(ArrayList<Externo> externos) {
        this.externos = externos;
    }

    public ArrayList<Usuario> getUsuarios() {
        return usuarios;
    }

    public void setUsuarios(ArrayList<Usuario> usuarios) {
        this.usuarios = usuarios;
    }

    public ArrayList<Entrenador> getEntrenadores() {
        return entrenadores;
    }

    public void setEntrenadores(ArrayList<Entrenador> entrenadores) {
        this.entrenadores = entrenadores;
    }

    public ArrayList<Clase> getClases() {
        return clases;
    }

    public void setClases(ArrayList<Clase> clases) {
        this.clases = clases;
    }

    private void inicializarDatos() {
        // Fechas base
        LocalDate hoy = LocalDate.now();

        // Crear membresías usando el constructor correcto
        MembresiaBasica membresiaBasica = new MembresiaBasica(
                TipoMembresia.MENSUAL,    // tipo
                30.0,                    // costo
                hoy,                     // fechaInicio
                hoy.plusMonths(1),       // fechaVencimiento (1 mes)
                true                     // estado = activo
        );

        MembresiaPremium membresiaPremium = new MembresiaPremium(
                TipoMembresia.ANUAL,
                60.0,
                hoy,
                hoy.plusMonths(3),       // 3 meses
                true
        );

        Membresia membresiaVip = new Membresia(
                TipoMembresia.TRIMESTRAL,
                120.0,
                hoy,
                hoy.plusYears(1),        // 1 año
                true
        );

        // Añadir usuarios de prueba (asegúrate de que los constructores de las subclases existan)
        usuarios.add(new Estudiante("Juan Pérez", "123", "3001112233", 21));
        usuarios.add(new TrabajadorUQ("María López", "456", "3012223344", 35));
        usuarios.add(new Externo("Carlos Díaz", "789", "3023334455", 28));
        clases.add(new Clase("Yoga", TipoClase.YOGA, "Lunes", 12, null ));

    }

    public Estudiante crearEstudiante(Estudiante estudiante){

        if(validarExistenciaUsuario(estudiante.getIdentificacion())){
            return null;
        }
        usuarios.add(estudiante);
        estudiantes.add(estudiante);
        return estudiante;
    }

    public TrabajadorUQ crearTrabajadorUQ(TrabajadorUQ trabajadorUQ){
        if(validarExistenciaUsuario(trabajadorUQ.getIdentificacion())){
            return null;
        }
        trabajadores.add(trabajadorUQ);
        usuarios.add(trabajadorUQ);
        return trabajadorUQ;
    }

    public Externo crearExterno(Externo externo){
        if(validarExistenciaUsuario(externo.getIdentificacion())){
            return null;
        }
        externos.add(externo);
        usuarios.add(externo);
        return externo;
    }

    public Usuario actualizarUsuario(String identificacion, Usuario usuario) {

        // Actualizar en la lista general
        for (Usuario u : usuarios) {
            if (u.getIdentificacion().equals(identificacion)) {
                u.setNombre(usuario.getNombre());
                u.setTelefono(usuario.getTelefono());
                u.setEdad(usuario.getEdad());
                break;
            }
        }

        // Actualizar en la lista específica según el tipo
        if (usuario instanceof Estudiante) {
            for (Estudiante c : estudiantes) {
                if (c.getIdentificacion().equals(identificacion)) {
                    c.setNombre(usuario.getNombre());
                    c.setTelefono(usuario.getTelefono());
                    c.setEdad(usuario.getEdad());
                    return c;
                }
            }
        } else if (usuario instanceof Externo) {
            for (Externo e : externos) {
                if (e.getIdentificacion().equals(identificacion)) {
                    e.setNombre(usuario.getNombre());
                    e.setTelefono(usuario.getTelefono());
                    e.setEdad(usuario.getEdad());
                    return e;
                }
            }
        } else if (usuario instanceof TrabajadorUQ) {
            for (TrabajadorUQ r : trabajadores) {
                if (r.getIdentificacion().equals(identificacion)) {
                    r.setNombre(usuario.getNombre());
                    r.setTelefono(usuario.getTelefono());
                    r.setEdad(usuario.getEdad());
                    return r;
                }
            }
        }

        return null;
    }


    public boolean eliminarUsuario(String identificacion) {
        Usuario usuario = encontrarUsuario(identificacion);

        if (usuario == null) {
            return false;
        }

        usuarios.remove(usuario);

        if (usuario instanceof Estudiante) {
            estudiantes.remove(usuario);
        } else if (usuario instanceof TrabajadorUQ) {
            trabajadores.remove(usuario);
        } else if (usuario instanceof Externo) {
            externos.remove(usuario);
        }

        return true;
    }


    public boolean asignarMembresiaAUsuario(Usuario usuario, Membresia membresia) {

        if (usuario == null || membresia == null) {
            return false;
        }

        // Asignar la membresía al usuario
        usuario.setMembresia(membresia);

        // Reemplazar el usuario ACTUALIZADO en las listas correspondientes

        if (usuario instanceof Estudiante) {
            actualizarEstudiante((Estudiante) usuario);
        } else if (usuario instanceof TrabajadorUQ) {
            actualizarTrabajador((TrabajadorUQ) usuario);
        } else if (usuario instanceof Externo) {
            actualizarExterno((Externo) usuario);
        }

        // Siempre actualizar también en la lista general
        actualizarUsuarioGeneral(usuario);

        return true;
    }

    private void actualizarEstudiante(Estudiante estudianteActualizado) {
        for (int i = 0; i < estudiantes.size(); i++) {
            if (estudiantes.get(i).getIdentificacion().equals(estudianteActualizado.getIdentificacion())) {
                estudiantes.set(i, estudianteActualizado);
                return;
            }
        }
    }

    private void actualizarTrabajador(TrabajadorUQ trabajadorActualizado) {
        for (int i = 0; i < trabajadores.size(); i++) {
            if (trabajadores.get(i).getIdentificacion().equals(trabajadorActualizado.getIdentificacion())) {
                trabajadores.set(i, trabajadorActualizado);
                return;
            }
        }
    }

    private void actualizarExterno(Externo externoActualizado) {
        for (int i = 0; i < externos.size(); i++) {
            if (externos.get(i).getIdentificacion().equals(externoActualizado.getIdentificacion())) {
                externos.set(i, externoActualizado);
                return;
            }
        }
    }

    private void actualizarUsuarioGeneral(Usuario usuarioActualizado) {
        for (int i = 0; i < usuarios.size(); i++) {
            if (usuarios.get(i).getIdentificacion().equals(usuarioActualizado.getIdentificacion())) {
                usuarios.set(i, usuarioActualizado);
                return;
            }
        }
    }


    public boolean validarExistenciaUsuario(String id){
        for(Usuario u: usuarios){
            if(u.getIdentificacion().equals(id)){
                return true;
            }
        }
        return false;
    }

    public Usuario encontrarUsuario(String identificacion){
        Usuario usuAux = null;
        for(Usuario u: usuarios){
            if(u.getIdentificacion().equals(identificacion)){
                usuAux = u;
            }
        }
        return usuAux;
    }

    public boolean crearClase(String nombre, String tipoStr, String horario, int cupoMaximo) {
        // Validar existencia
        for (Clase c : clases) {
            if (c.getNombre().equalsIgnoreCase(nombre)) {
                return false; // ya existe
            }
        }

        // Convertir tipo de String a TipoClase
        TipoClase tipo;
        try {
            tipo = TipoClase.valueOf(tipoStr.toUpperCase());
        } catch (IllegalArgumentException e) {
            // tipo inválido
            return false;
        }

        Clase nuevaClase = new Clase(nombre, tipo, horario, cupoMaximo, null);
        clases.add(nuevaClase);
        return true;
    }

    public boolean agregarUsuarioAClase(Usuario usuario, Clase clase) {
        for (Clase c : clases) {
            if (c.equals(clase)) {
                return c.agregarUsuario(usuario);
            }
        }
        return false; // Clase no encontrada
    }

    public boolean existeEntrenador(String identificacion) {
        for (Entrenador e : entrenadores) {
            if (e.getIdentificacion().equals(identificacion)) {
                return true; // Ya existe
            }
        }
        return false; // No existe
    }

    public boolean registrarEntrenador(String nombre, String identificacion, Horario horario) {

        // Verificar si ya existe por identificación
        if (existeEntrenador(identificacion)) {
            return false; // No se crea
        }

        // Crear el objeto y agregarlo a la lista
        Entrenador nuevo = new Entrenador(nombre, identificacion, horario);
        entrenadores.add(nuevo);

        return true;
    }



    public Usuario login(String identificacion, String contrasena){
        Usuario usuAux = null;
        for(Usuario u: usuarios){
            if(identificacion.equals(u.getIdentificacion())){
                if(u.getContrasena().equals(contrasena)){
                    usuAux = u;
                }
            }
        }
        return usuAux;
    }





}
