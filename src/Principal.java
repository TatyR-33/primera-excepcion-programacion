/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;

/**
 *
 * @author btrod
 */
public class Principal {
    public static void main(String[] args) {
        Scanner teclado = new Scanner(System.in);
        System.out.println("Introduce el telefono (6,7,9");
        String telefono =teclado.next();
        try{
        if(telefono.charAt(0)!='6'){
            throw new ExcepcionTelefono("Numero no empieza por 6");
        }
        }catch (ExcepcionTelefono e){
            
        }
    }

}
