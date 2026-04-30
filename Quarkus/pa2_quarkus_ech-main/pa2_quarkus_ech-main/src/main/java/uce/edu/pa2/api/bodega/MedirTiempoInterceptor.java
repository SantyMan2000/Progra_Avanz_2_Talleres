package uce.edu.pa2.api.bodega;

import jakarta.annotation.Priority;
import jakarta.interceptor.AroundInvoke;
import jakarta.interceptor.Interceptor;
import jakarta.interceptor.InvocationContext;

@MedirTiempo
@Interceptor
@Priority(2)
public class MedirTiempoInterceptor {
    @AroundInvoke // le dice a este  metodo q se ejecutara alrededor de la ejecucion de un metodo
    public Object medir(InvocationContext context)throws Exception{
        System.out.println("Se ejecuto antes del metodo");
        System.out.println("Metodo Interceptado:"+context.getMethod().getName());
        long inicio = System.currentTimeMillis();

        //Inicia la ejecucion del metodo
        //si no se llama al proceed, nunca se ejecuta el metodo
        Object resultado = context.proceed();
        //pasa a la linea 17 una vez que se termine de ejecutar el metodo de negocio


        long fin = System.currentTimeMillis()
;

        long tiempoTranscurrido= fin -inicio;
        System.out.println("Tiempo transcurrido: "+ tiempoTranscurrido );
        return resultado;
    }

}
