/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package observer2;

import java.util.*;

/**
 *
 * @author labesp
 */
public class Producto {
    private String nombrePro;
    private List<Cliente> clientes= new ArrayList<>();

    public Producto(String nombrePro) {
        this.nombrePro = nombrePro;
    }
    
    public void agregarCliente(Cliente cliente){
        clientes.add(cliente);
    }
    public void notoficador(String mensaje){
        for(Cliente cliente:clientes){
            cliente.actualizar(mensaje);
        
        }
    }
    public void mostrarCliente(){
        System.out.println("Clientes notificados "+nombrePro +":");
        for(Cliente cliente:clientes){
            System.out.println("-"+cliente.getNombre());
        
        }
    
    }
}
