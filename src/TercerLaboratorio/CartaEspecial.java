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
import javax.swing.ImageIcon;

public class CartaEspecial extends Carta{
    private boolean TurnoExtra;
    
    public CartaEspecial(String id, ImageIcon Frente, ImageIcon Detras){
        super(id,Frente,Detras);
        this.TurnoExtra=true;
        
    }
    @Override
    public void mostrar(){
        this.descubierta=true;
        System.out.println("Esta es una carta especial! Tienes un turno extra!");
    }
    
    @Override
    public void ocultar(){
        if(!emparejada){
            this.descubierta=false;
        }
    }
    public boolean esTurnoExtra(){
        return TurnoExtra;
    }
}
