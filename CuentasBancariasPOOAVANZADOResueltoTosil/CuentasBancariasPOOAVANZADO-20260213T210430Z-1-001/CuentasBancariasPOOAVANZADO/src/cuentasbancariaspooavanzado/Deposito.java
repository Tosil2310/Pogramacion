/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuentasbancariaspooavanzado;

import java.time.LocalDate;

/**
 *
 * @author Alumnos DAW
 */
public class Deposito extends CuentaBancaria{

    public Deposito(Cliente titular, double saldo, LocalDate fechaApertura) {
        super(titular, saldo, fechaApertura);
        this.Tae=Banco.getINTERES_DEPOSITO();
    }
    
    @Override
    protected void reintegro(double importe) {
        System.out.println("Error: No se puede realizar esta accion ya que es una cuenta de deposito");
    }

    @Override
    protected void ingreso(double importe) {
        System.out.println("Error: No se puede realizar esta accion ya que es una cuenta de deposito");
    }

    @Override
    protected void transferencia(CuentaBancaria c, double importe) {
        System.out.println("Error: No se puede realizar esta accion ya que es una cuenta de deposito");
    }
    
}
