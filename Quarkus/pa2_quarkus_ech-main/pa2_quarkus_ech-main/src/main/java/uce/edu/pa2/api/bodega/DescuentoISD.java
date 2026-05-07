package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(2)
public class DescuentoISD  implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando descuento ISD");
        double valorADescontar = valor * 0.20;
       return valor -valorADescontar;
        
     
    }

}
