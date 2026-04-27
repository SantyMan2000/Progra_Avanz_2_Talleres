package uce.edu.pa2.api.bodega;


import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorVentaLinea {

    @Inject
    private EstadisticasVentasGlobales estadisticasVentasGlobales;

    @Inject// Aqui como inyecto Trakin venta se crea un objeto
    private TrakingVenta trakingVenta;

    public void procesar(Venta venta) {
        this.trakingVenta.iniciar();
        // Inicia la venta
        System.out.println("Procesando pedido");
        // Consultando el stock de cada item
        // consultando en la base de datos
        // finalizando la venta
        // voy a simular que el proceso de venta tarda 1 segundo
        try {
            Thread.sleep(100);
        } catch (Exception e) {

        }
        this.trakingVenta.finalizar();
        // Registra estadisticas globales
        this.estadisticasVentasGlobales.registrarVenta(venta.getTotal());

    }

}