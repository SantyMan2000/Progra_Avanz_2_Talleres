package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@Log
@Interceptor
@Priority(2)
public class LogInterceptor {
    @AroundInvoke // le dice a este  metodo q se ejecutara alrededor de la ejecucion de un metodo
    public Object medir(InvocationContext context)throws Exception{
        System.out.println("Se ejecuto Log antes del metodo");
        System.out.println("Interceptado el metodo :" + context.getMethod().getName());
        Object [] args = context.getParameters();

        for(int i=0; i< args.length; i++){
            System.out.println("argumento: "+ args[i]);
            Object objs = args[i];
            Venta venta = (Venta) objs;
            System.out.println(venta.getCliente());
            System.out.println(venta.getTotal());
        }

        Object resultado = context.proceed();
      


       
;

      
        
        return resultado;
    }

}
