
package TercerLaboratorio;

/**
 *
 * @author David Suazo Palao
 */
import javax.swing.ImageIcon;

public abstract class Carta {
    protected String id;
    protected ImageIcon Frente;
    protected ImageIcon Detras;
    protected boolean descubierta;
    protected boolean emparejada;
    
    public Carta(String id, ImageIcon Frente, ImageIcon Detras){
        this.id=id;
        this.Frente=Frente;
        this.Detras=Detras;
        this.descubierta=false;
        this.emparejada=false;
    }
    
    public abstract void mostrar();
    public abstract void ocultar();
    
    public boolean esPareja(Carta otraCarta){
        if(otraCarta ==null) return false;
        return this.id.equalsIgnoreCase(otraCarta.getId());
        
    }

    public String getId() {
        return id;
    }

    public ImageIcon getFrente() {
        return Frente;
    }

    public ImageIcon getDetras() {
        return Detras;
    }
    
    public boolean isDescubierta(){
        return descubierta;
    }
    public boolean isEmparejada(){
        return emparejada;
    }
    
    public void setEmparejada(boolean emparejada){
        this.emparejada=emparejada;
    }
}
