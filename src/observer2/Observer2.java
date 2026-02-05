/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package observer2;

import java.util.*;

/**
 *
 * @author labesp
 */
public class Observer2 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        Scanner sc= new Scanner(System.in);
        int opcion;
        Producto producto = null;
        
        boolean apagarBucle= true;
        do{
            System.out.println("=====NOTIFICACIONES=======");
            System.out.println("1.Agregar producto");
            System.out.println("2.Agregar Cliente");
            System.out.println("3.Ver clientes notificados ");
            System.out.println("4.SALIR");
            opcion = sc.nextInt();
            sc.nextLine();
            switch(opcion){
                case 1:
                    System.out.println("INGRESE EL NOMBRE DEL PRODUCTO:");
                    String nproducto = sc.nextLine();
                    producto = new Producto(nproducto);
                    
                    break;
                case 2:
                    System.out.println("INGRESE EL CLIENTE:");
                    String nCliente= sc.nextLine();
                    producto.agregarCliente(new Tienda(nCliente));
                    break;
                case 3:
                    producto.mostrarCliente();
                    break;
                case 4:
                    apagarBucle= false;
                    break;
                default:
                    System.out.println("OPCION INVALIDA INTENTE DENUEVO.....");
            }
        
        }while(apagarBucle); 
    }
    
}
