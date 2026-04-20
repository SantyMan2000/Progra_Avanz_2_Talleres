package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped 
public class ComprobanteFisicoPapel implements ComprobanteEstrategia {
    @Override
    public void generar(String cliente, double total) {
        System.out.println("[PAPEL FÍSICO] Imprimiendo ticket para " + cliente);
    }
}