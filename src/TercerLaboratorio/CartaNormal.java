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

public class CartaNormal extends Carta{
    public CartaNormal(String id, ImageIcon Frente, ImageIcon Detras ){
        super(id,Frente,Detras);
    }
    @Override
    public void mostrar(){
        this.descubierta=true;
    }
    
    @Override
    public void ocultar(){
        if(!emparejada){
            this.descubierta=false;
        }
    }
}
