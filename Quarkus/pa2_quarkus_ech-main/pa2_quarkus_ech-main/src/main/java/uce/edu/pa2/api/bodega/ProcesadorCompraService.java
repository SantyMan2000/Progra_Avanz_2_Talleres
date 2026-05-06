package uce.edu.pa2.api.bodega;
import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.inject.Instance;
import jakarta.inject.Inject;

@ApplicationScoped
public class ProcesadorCompraService {

    @Inject
    private Instance<Descuento> descuentos;

       @Inject
    private  Instance<Impuesto> impuestos;
 
   public void procesar(Compra compra){

        double total = compra.getSubTotal();

        //para descuentos
        for(Descuento des : descuentos) {
            total =  des.aplicar(compra.getSubTotal());
            System.out.println("Total con DESCUENTO: " + total);


            }
            System.out.println("IMPUESTOS");

             for(Impuesto imp : impuestos) {

            double antes = total;
            total = imp.aplicar(total);
             

        }
            compra.setTotal(total);



       
        System.out.println("Su valor a pagar con impuestos es:" + compra.getTotal());








   

    }

}