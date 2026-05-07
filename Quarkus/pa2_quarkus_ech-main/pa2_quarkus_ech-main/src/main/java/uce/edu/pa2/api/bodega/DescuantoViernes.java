package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped
@Priority(4)
public class DescuantoViernes implements Descuento {

    @Override
    public double aplicar(double valor) {
        System.out.println("Aplicando descuento Viernes");
        double valorADescontar = valor * 0.40;
        return valor - valorADescontar;
     
    }

}
