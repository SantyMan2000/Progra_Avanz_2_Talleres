package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped

public class ProcesadorVentaServiceTiempo {

    @Inject
    
    private EstadisticasVentasGlobales estadisticasVentasGlobales;
    @Log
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
        System.out.println("final del pedido");
        this.reProcesar(venta); // no se ejecuta el interceptor del metodo porque es una llamda interna
    }
    @MedirTiempo
    
    public void reProcesar(Venta venta){
        //System.out.println("Entro al metodo con los siguientes valores:" + venta.getCliente());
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
