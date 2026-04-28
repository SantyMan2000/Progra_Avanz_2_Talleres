package uce.edu.pa2.api.bodega;

import io.quarkus.runtime.Quarkus;
import io.quarkus.runtime.QuarkusApplication;
import io.quarkus.runtime.annotations.QuarkusMain;
import jakarta.inject.Inject;
import  jakarta.persistence.criteria.CriteriaBuilder.In;

 
@QuarkusMain
public class Main {
        public static void main(String... args) {
        Quarkus.run(App.class, args);
    }

    public static class App implements QuarkusApplication {
         @Inject
        private ProcesadorVentaServiceTiempo procesadorVentaServiceTiempo;
       @Inject
       private InventarioService inventarioService;
      
 
        @Override
        public int run(String... arg) {

                Venta v1 = new Venta("Marco Saltos", 70);
               this.procesadorVentaServiceTiempo.procesar(v1); 
               this.procesadorVentaServiceTiempo.reProcesar(v1);
                this.inventarioService.procesar(v1);

 
            return 0;
        }
    }
}
