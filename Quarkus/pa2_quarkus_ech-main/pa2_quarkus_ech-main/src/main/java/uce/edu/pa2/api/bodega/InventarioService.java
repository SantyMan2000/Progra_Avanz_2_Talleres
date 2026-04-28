package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
  @ApplicationScoped
public class InventarioService {
  
    @MedirTiempo
     public void procesar(Venta venta) {
        //this.trakingVenta.reiniciar();
       
        // Inicia la venta
        System.out.println("Procesando pedido");
        // Consultando el stock de cada item
        // consultando en la base de datos
        // finalizando la venta
        // voy a simular que el proceso de venta tarda 1 segundo
        try {
            Thread.sleep(500);
        } catch (Exception e) {

        }
        

    }}
