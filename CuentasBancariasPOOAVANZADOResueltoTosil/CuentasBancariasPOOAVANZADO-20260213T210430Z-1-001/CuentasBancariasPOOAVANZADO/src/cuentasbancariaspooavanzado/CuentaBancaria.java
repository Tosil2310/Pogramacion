/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuentasbancariaspooavanzado;
import java.time.*;
import java.time.temporal.ChronoUnit;
/**
 *
 * @author Alumnos DAW
 */
public abstract class CuentaBancaria {
    protected int numero;
    private static int Contador=1001;
    protected Cliente titular;
    protected double saldo;
    protected LocalDate fechaApertura;
    protected double Tae;

    public CuentaBancaria(Cliente titular, double saldo, LocalDate fechaApertura) {
        this.numero=Contador;
        Contador++;
        this.titular = titular;
        this.saldo = saldo;
        this.fechaApertura = fechaApertura;
    }

    public int getNumero() {
        return numero;
    }
    
    
    
    protected double calcularIntereses(){
        double InteresCalculado=0;
        int meses =(int) ChronoUnit.MONTHS.between(fechaApertura, LocalDate.now());
            InteresCalculado=(this.Tae*0.01*this.saldo*meses)/12;
        return InteresCalculado;
    }
    
    @Override
    public String toString(){
        String cadena;
        if(this instanceof CuentaCorriente){
            cadena="CuentaCorriente: "+this.numero+"\t"+this.titular.getNombre()+"\t"+this.saldo+"\t"+this.calcularIntereses();
        }
        else{
            cadena="Deposito: "+"\t"+this.numero+"\t"+this.titular.getNombre()+"\t"+this.saldo+"\t"+this.calcularIntereses();
        }
            
        return cadena;
    }
    
    protected abstract void reintegro(double importe);
    protected abstract void ingreso(double importe);
    protected abstract void transferencia(CuentaBancaria c,double importe);
    
}
