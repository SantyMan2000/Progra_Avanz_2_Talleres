package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoServicio implements Impuesto {
   @Override
    public double aplicar(double monto) {
                System.out.println("Aplciando impuesto del SERVICIO ");
       double montoImpuesto = monto * 0.10;
        return monto + montoImpuesto;
    }
}