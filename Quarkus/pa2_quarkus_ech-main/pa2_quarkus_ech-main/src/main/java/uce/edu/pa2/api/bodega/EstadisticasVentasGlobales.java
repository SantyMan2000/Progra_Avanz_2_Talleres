package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;

@ApplicationScoped

public class EstadisticasVentasGlobales {
    private int totalVentas =0;
    private double montoTotalVendido=0;

    public void registrarVenta(double totalVentaIndividual){
        this.totalVentas++;
        this.montoTotalVendido += totalVentaIndividual;

    }

    public void mostrarEstadisticasGlobales(){
        System.out.println("ESTADISTICAS GLOBALES");
        System.out.println("CANTIDAD DE VENTAS: " + totalVentas);
        System.out.println("VALOR total vendido: " + montoTotalVendido);
    }

}
