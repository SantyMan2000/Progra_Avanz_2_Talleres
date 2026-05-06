package uce.edu.pa2.api.bodega;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
public class ImpuestoIVA implements Impuesto {

    
    @Override
    public double aplicar(double monto) {
                System.out.println("Aplciando impuesto del IVA ");
double montoImpuesto = monto * 0.15;
        return monto + montoImpuesto;
    }
}