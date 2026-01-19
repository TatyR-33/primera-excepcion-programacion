/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.Scanner;
import java.util.Arrays;
/**
 *
 * @author btrod
 */
public class ExcepcionTelefono extends Exception {
    
    public ExcepcionTelefono(){
        
    }
    public ExcepcionTelefono(String message){
        super(message);
        
    }
   
    @Override
    public String getMessage() {
        return super.getMessage(); }

}
