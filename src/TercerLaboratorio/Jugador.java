/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */
package TercerLaboratorio;

/**
 *
 * @author David Suazo Palao
 */
public class Jugador {
    private String nombre;
    private int aciertos;
    
    public Jugador(String nombre){
        this.nombre=nombre;
        this.aciertos=0;
    }
    public void incrementarAciertos(){
        this.aciertos++;
    }
    public String getNombre(){ 
        return nombre;
    }
    public int getAciertos(){
        return aciertos;
    }
}
