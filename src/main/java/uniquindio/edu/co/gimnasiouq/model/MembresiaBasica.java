package uniquindio.edu.co.gimnasiouq.model;

import java.time.LocalDate;

public class MembresiaBasica  extends Membresia{

    public MembresiaBasica( TipoMembresia tipo, double costo, LocalDate fechaInicio, LocalDate fechaVencimiento, boolean estado) {
        super( tipo, costo, fechaInicio, fechaVencimiento, estado);
    }
    public MembresiaBasica() {}


}
