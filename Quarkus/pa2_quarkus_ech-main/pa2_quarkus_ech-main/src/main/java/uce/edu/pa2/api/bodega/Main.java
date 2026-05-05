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
            private ProcesadorCompraService compraService;
       
      
 
        @Override
        public int run(String... arg) {
            Compra comp1 = new Compra("Marco Saltos",Double.valueOf(100));
            this.compraService.procesar(comp1);

              

            return 0;
        }
    }
}
