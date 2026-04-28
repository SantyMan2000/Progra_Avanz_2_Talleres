package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped

public class ProcesadorVentaServiceTiempo {

    @Inject
    
    private EstadisticasVentasGlobales estadisticasVentasGlobales;
    
    @MedirTiempo
    public void procesar(Venta venta){
                //inicia la venta
        System.out.println("Procesando pedido");
        //consultando el stock de cada item
        //consutando en la base de datos
        //finaliza la venta
        //VOY A SIMULAR TIEMPO DE DEMORA
        try{
            Thread.sleep(1000); 
        } catch(Exception e){
           
        }
       
      


        //registrar estadisticas
        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
        System.out.println("");
    }
    @MedirTiempo
    public void reProcesar(Venta venta){
                //inicia la venta
        System.out.println("REProcesando pedido");
        //consultando el stock de cada item
        //consutando en la base de datos
        //finaliza la venta
        //VOY A SIMULAR TIEMPO DE DEMORA
        try{
            Thread.sleep(250); 
        } catch(Exception e){
           
        }
       
      


        //registrar estadisticas
        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
        System.out.println("FINALIZANDO EL REPROCESO");
    }

}
