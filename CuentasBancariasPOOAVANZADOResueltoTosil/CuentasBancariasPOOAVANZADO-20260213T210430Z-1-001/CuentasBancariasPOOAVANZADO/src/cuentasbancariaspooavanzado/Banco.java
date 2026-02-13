/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cuentasbancariaspooavanzado;
import java.time.LocalDate;
import java.util.*;
/**
 *
 * @author Alumnos DAW
 */
public class Banco {
    private String nombre;
    private ArrayList<CuentaBancaria>listaCuentas;
    private ArrayList<Cliente>listaClientes;
    private final static int INTERES_DEPOSITO=5;
    private final static int INTERES_CUENTACORRIENTE=0;
    
    public Banco(String nombre) {
        this.nombre = nombre;
        this.listaClientes=new ArrayList();
        this.listaCuentas=new ArrayList();
    }

    public static int getINTERES_DEPOSITO() {
        return INTERES_DEPOSITO;
    }

    public static int getINTERES_CUENTACORRIENTE() {
        return INTERES_CUENTACORRIENTE;
    }

    public ArrayList<CuentaBancaria> getListaCuentas() {
        return listaCuentas;
    }

    public ArrayList<Cliente> getListaClientes() {
        return listaClientes;
    }
    
    public void nuevoCliente(String dni,String nombre,String apellidos){
        Cliente cliente=new Cliente(dni, nombre, apellidos);
        nuevoCliente(cliente);
    }
    
    public void nuevoCliente(Cliente c){
        listaClientes.add(c);
    }
    //tipo de cuenta corriente CC y tipo deposito D
    public void nuevaCuenta(Cliente titular, double saldo, LocalDate fechaApertura,String tipo){
        CuentaBancaria cb;
        if(tipo.equals("CC")){
            cb=new CuentaCorriente(titular, saldo, fechaApertura);
        }
        else {
            cb=new Deposito(titular, saldo, fechaApertura);
        }
        listaCuentas.add(cb);
    }
    
    public void listarEstadoCuentas(){
       for(CuentaBancaria cb:listaCuentas){
           System.out.println(cb.toString());
       }
    }
    
    public boolean buscarCuenta(int numero){
        boolean Encontrado=false;
        for(CuentaBancaria cb:listaCuentas){
            if(numero==cb.numero){
                 Encontrado=true;
            }
        }
        return Encontrado;
    }
}
