package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ClaseIntermedia {

@Inject
    private AmbitoAplicacion ambitoAplicacion;

    public void imprimirObjetoValor(){
        System.out.println(ambitoAplicacion);
        System.out.println(this.ambitoAplicacion.incrementar());
    }

}
