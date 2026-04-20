package uce.edu.pa2.api.bodega;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ComprobanteSelector {
    @Inject
    private ComprobantePdfDigital pdf;
    @Inject
    private ComprobanteFisicoPapel fisico;

    public ComprobanteEstrategia seleccionar(String destino) {
        // si tiene destino se envia pdf digital si es nulo o vacio es fisico.
        if (destino != null && !destino.isEmpty()) {
            return pdf;
        } else {
            return fisico;
        }
    }
}