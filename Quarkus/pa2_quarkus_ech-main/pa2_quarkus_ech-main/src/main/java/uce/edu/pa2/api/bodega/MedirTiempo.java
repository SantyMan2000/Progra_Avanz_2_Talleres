package uce.edu.pa2.api.bodega;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

import jakarta.interceptor.InterceptorBinding;

@InterceptorBinding
//indicamos que va a ser un interceptor
@Target({ElementType.METHOD, ElementType.TYPE}) //el objetivo, yo quiero que se ejecute en metodos
@Retention(RetentionPolicy.RUNTIME)
//declaracion del interceptor

public @interface MedirTiempo {



}
