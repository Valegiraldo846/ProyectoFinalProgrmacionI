package uniquindio.edu.co.gimnasiouq.factory;

import uniquindio.edu.co.gimnasiouq.model.Gimnasio;

public class ModelFactory {

    private static ModelFactory instance;

    private Gimnasio gimnasio;

    private ModelFactory() {
        gimnasio = new Gimnasio();
    }

    public static ModelFactory getInstance() {
        if (instance == null) {
            instance = new ModelFactory();
        }
        return instance;
    }

    public Gimnasio getGimnasio() {
        return gimnasio;
    }
}

