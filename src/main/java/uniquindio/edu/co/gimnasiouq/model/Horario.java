package uniquindio.edu.co.gimnasiouq.model;

import java.time.LocalTime;

public class Horario {

    private LocalTime horaInicio;
    private LocalTime horaFinal;
    private String dia;

    public Horario(LocalTime horaInicio, LocalTime horaFinal, String dia) {
        this.horaInicio = horaInicio;
        this.horaFinal = horaFinal;
        this.dia = dia;
    }

    public LocalTime getHoraInicio() {
        return horaInicio;
    }

    public void setHoraInicio(LocalTime horaInicio) {
        this.horaInicio = horaInicio;
    }

    public LocalTime getHoraFinal() {
        return horaFinal;
    }

    public void setHoraFinal(LocalTime horaFinal) {
        this.horaFinal = horaFinal;
    }

    public String getDia() {
        return dia;
    }

    public void setDia(String dia) {
        this.dia = dia;
    }
}
