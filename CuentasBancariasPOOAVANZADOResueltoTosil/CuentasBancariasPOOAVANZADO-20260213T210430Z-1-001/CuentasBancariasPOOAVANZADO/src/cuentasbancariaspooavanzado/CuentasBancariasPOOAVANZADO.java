/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package cuentasbancariaspooavanzado;
import java.time.LocalDate;
import java.time.Month;
import java.util.*;
/**
 *
 * @author Alumnos DAW
 */
public class CuentasBancariasPOOAVANZADO {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner teclado=new Scanner(System.in);
        LocalDate fecha=LocalDate.of(2021, 1, 01);
        int opcion;
        boolean salir=false;
        Banco banco=new Banco("TosilBank");
        Cliente c1=new Cliente("55555555T", "Alicia", "Garcia");
        Cliente c2=new Cliente("55555555T", "Pedro", "Gomez");
        ArrayList<Cliente>listaClientes=banco.getListaClientes();
        ArrayList<CuentaBancaria>listaCuentas=banco.getListaCuentas();
        listaClientes.add(c1);
        listaClientes.add(c2);
        CuentaBancaria cuenta1=new CuentaCorriente(c1, 1000, fecha);
        CuentaBancaria cuenta2=new Deposito(c1, 50000, fecha);
        CuentaBancaria cuenta3=new CuentaCorriente(c2, 1, fecha);
        listaCuentas.add(cuenta1);
        listaCuentas.add(cuenta2);
        listaCuentas.add(cuenta3);
        
         do{
            System.out.println("****************************");
            System.out.println("Estados de las cuentas");
            System.out.println("****************************");
            System.out.println("\t TIPO \t NUM \t TITULAR  SALDO  INTERESES");
            banco.listarEstadoCuentas();
            System.out.println("Opciones");
            System.out.println("1. Hacer ingreso");
            System.out.println("2. Hacer retirada");
            System.out.println("3. Listar cuentas");
            System.out.println("4. Hacer transaccion");
            System.out.println("5. Salir del sistema");
    
            System.out.print(">Elige una opcion:");
            opcion = Integer.parseInt(teclado.nextLine());
            
            switch (opcion){
                case 1: 
                        System.out.print("Seleccione la cuenta desde la que quiere hacer el ingreso: ");
                        int opcionCuenta=Integer.parseInt(teclado.nextLine());
                        boolean encontrada=banco.buscarCuenta(opcionCuenta);
                        if(encontrada){
                            System.out.print("Introduzca la cantidad para ingresar: ");
                            int cantidad=Integer.parseInt(teclado.nextLine());
                            for(CuentaBancaria cb:listaCuentas){
                                if(cb.numero==opcionCuenta){
                                    cb.ingreso(cantidad);
                                }
                            }
                        }
                        else{
                            System.out.println("Cuenta no econtrada");
                        }
                    break;
                case 2:
                        System.out.print("Seleccione la cuenta desde la que quiere hacer la retirada: ");
                        int opcionCuentaR=Integer.parseInt(teclado.nextLine());
                        boolean encontradaR=banco.buscarCuenta(opcionCuentaR);
                        if(encontradaR){
                            System.out.print("Introduzca la cantidad para retirar: ");
                            int cantidad=Integer.parseInt(teclado.nextLine());
                            for(CuentaBancaria cb:listaCuentas){
                                if(cb.saldo<cantidad){
                                    System.out.println("Saldo insuficiente");
                                }
                                else{
                                    cb.reintegro(cantidad);
                                }
                                
                            }
                        }
                        else{
                            System.out.println("Cuenta no encontrada");
                        }
                    break;
                case 3:
                        banco.listarEstadoCuentas();
                        System.out.println("");
                    break;
                case 4:
                        System.out.print("Seleccione la cuenta desde la que quiere hacer la transferencia: ");
                        int opcionCuentaT=Integer.parseInt(teclado.nextLine());
                        boolean encontradaT=banco.buscarCuenta(opcionCuentaT);
                        if(encontradaT){
                            System.out.print("Introduzca la cantidad para tranferir: ");
                            int cantidad=Integer.parseInt(teclado.nextLine());
                            System.out.print("Seleccione la cuenta a la que quieres hacer la transferencia: ");
                            int opcionCuentaT2=Integer.parseInt(teclado.nextLine());
                            boolean encontradaT2=banco.buscarCuenta(opcionCuentaT2);
                            for(CuentaBancaria cb:listaCuentas){
                                if(cb.numero==opcionCuentaT){
                                if(cb.saldo>=cantidad){
                                for(CuentaBancaria cb2:listaCuentas)
                                if(encontradaT2 && cb2.numero==opcionCuentaT2)
                                    cb.transferencia(cb2, cantidad);
                                    break;
                                }
                                }
                                else{
                                    System.out.println("Saldo insuficiente");
                                    break;
                                }
                            }
                            
                        }
                        else{
                            System.out.println("Cuenta no encontrada");
                        }
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    salir=true;
                    break;
                default:
                    System.out.println("Opion incorrecta.");
            }
        }while (!salir);
    }
    
}
