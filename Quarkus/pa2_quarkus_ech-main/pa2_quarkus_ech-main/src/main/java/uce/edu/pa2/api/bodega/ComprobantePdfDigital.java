package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ComprobantePdfDigital implements ComprobanteEstrategia {

    @Override
    public void generar(String cliente, double total) {
        System.out.println("Generando comprobante PDF digital para el cliente: " + cliente + " con total: " + total);
    }

}
