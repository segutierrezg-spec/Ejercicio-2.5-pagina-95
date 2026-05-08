
package com.mycompany.ejercicio2.pag95;
import java.util.Scanner;
public class Ejercicio25pag95 {

    public static void main(String[] args) {
        String nombresTitular;
        String apellidosTitular;
        int numeroCuenta;
        tipo tipoCuenta;
        float saldo = 0;
        float valorConsignar;
        float valorRetirar;
        
        Scanner entrada = new Scanner(System.in);
        
        System.out.println("Ingrese los nombres del titular:");
        nombresTitular = entrada.next();
        
        System.out.println("Ingrese los apellidos del titular:");
        apellidosTitular = entrada.next();
        
        System.out.println("Ingrese el numero de cuenta:");
        numeroCuenta = entrada.nextInt();
        
        CuentaBancaria cuenta = new CuentaBancaria(nombresTitular, apellidosTitular, numeroCuenta, tipo.AHORROS);
        cuenta.imprimir();
        
        System.out.println("Ingrese el valor a consignar:");
        valorConsignar = entrada.nextFloat();
        
        cuenta.consignar(valorConsignar);
        
        System.out.println("Ingrese el valor a retirar:");
        valorRetirar = entrada.nextFloat();
        
        cuenta.retirar(valorRetirar);
    }
}
