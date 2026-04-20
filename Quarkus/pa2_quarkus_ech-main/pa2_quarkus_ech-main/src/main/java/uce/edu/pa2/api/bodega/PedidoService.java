package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.inject.Inject;

@ApplicationScoped
public class PedidoService {

    @Inject
    private NotificadorSelector selector;

    @Inject
    private ComprobanteSelector comprobanteSelector; // Nueva inyección para la tarea

    public void registrar(Pedido pedido, PagoEstrategia pago) {
        System.out.println("Registrando pedido");
        System.out.println("cliente: " + pedido.getCliente());
        System.out.println("Total: " + pedido.getTotal());
        System.out.println("Guardando en la base de datos");
        
        // 1. Ejecutar el pago según la estrategia (Tarjeta o Efectivo)
        pago.realizar(pedido.getTotal());

        // 2. TAREA: Selección y generación de comprobante
        // Si el destino tiene datos -> PDF Digital
        // Si el destino es nulo o vacío -> Físico
        ComprobanteEstrategia comprobante = this.comprobanteSelector.seleccionar(pedido.getDestino());
        comprobante.generar(pedido.getCliente(), pedido.getTotal());

        // 3. Notificación (Mail, SMS o Whatsapp según el monto)
        Notificador notificador = this.selector.seleccionar(pedido.getTotal());
        notificador.enviar(pedido.getDestino(), "Pedido y comprobante procesados exitosamente");
    }
}