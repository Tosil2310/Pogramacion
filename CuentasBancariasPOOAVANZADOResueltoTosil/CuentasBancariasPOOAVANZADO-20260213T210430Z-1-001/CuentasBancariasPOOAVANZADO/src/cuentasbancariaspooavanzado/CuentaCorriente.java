/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuentasbancariaspooavanzado;
import java.util.*;
import java.time.LocalDate;

/**
 *
 * @author Alumnos DAW
 */
public class CuentaCorriente extends CuentaBancaria{
    
    public CuentaCorriente(Cliente titular, double saldo, LocalDate fechaApertura) {
        super(titular, saldo, fechaApertura);
        this.Tae=Banco.getINTERES_CUENTACORRIENTE();
    }
    
    @Override
    protected void reintegro(double importe) {
       this.saldo=saldo-importe;
    }

    @Override
    protected void ingreso(double importe) {
        this.saldo=saldo+importe;
}
     
    @Override
    protected void transferencia(CuentaBancaria c, double importe) {
        this.reintegro(importe);
        c.ingreso(importe);
    }
}
    


