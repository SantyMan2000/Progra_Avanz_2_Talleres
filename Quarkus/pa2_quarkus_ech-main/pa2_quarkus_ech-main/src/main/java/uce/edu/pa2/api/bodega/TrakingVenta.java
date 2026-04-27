package uce.edu.pa2.api.bodega;

import jakarta.enterprise.context.ApplicationScoped;
import jakarta.enterprise.context.Dependent;

@Dependent
public class TrakingVenta {
private long tiempoInicio=0;
private long tiempoFinal=0;
 private long tiempoTotalAcumulado = 0;
    private int numeroOperaciones = 0;

public void iniciar(){
    this.tiempoInicio= this.tiempoInicio + System.currentTimeMillis();
    this.tiempoInicio = System.currentTimeMillis();
}


public void finalizar(){
    this.tiempoFinal= this.tiempoFinal + System.currentTimeMillis();
     this.tiempoFinal = System.currentTimeMillis();
    long tiempoEjecucion= this.tiempoFinal-this.tiempoInicio;

     this.tiempoTotalAcumulado += tiempoEjecucion;
        this.numeroOperaciones++;
    
    System.out.println("Tiempo ejecucion: "+ tiempoEjecucion); 
     System.out.println("Tiempo acumulado: " + this.tiempoTotalAcumulado + " ms");
        System.out.println("Número de operaciones: " + numeroOperaciones);
}



}
