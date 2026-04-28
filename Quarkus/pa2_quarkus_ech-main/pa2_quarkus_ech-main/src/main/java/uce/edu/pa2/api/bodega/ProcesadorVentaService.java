package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped

public class ProcesadorVentaService {

    @Inject
    
    private EstadisticasVentasGlobales estadisticasVentasGlobales;
    @Inject
    private TrakingVenta trakingVenta;

    public void procesar(Venta venta){
        

        this.trakingVenta.iniciar();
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
       
        this.trakingVenta.finalizar();


        //registrar estadisticas
        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());
    }

}
