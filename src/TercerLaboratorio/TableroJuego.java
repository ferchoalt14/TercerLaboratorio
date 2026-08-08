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
import javax.swing.JOptionPane;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class TableroJuego implements GameInterface, TurnInterface {
    private Carta[] cartas;
    private Jugador jugador1;
    private Jugador jugador2;
    private Jugador jugadorActual;
    private int parejasEncontradas;
    private static final int parejas_totales=18;
    
    public TableroJuego (String nombreJ1, String nombreJ2){
        this.jugador1=new Jugador(nombreJ1);
        this.jugador2=new Jugador(nombreJ2);
        this.jugadorActual= jugador1;
        this.cartas=new Carta[36];
        this.parejasEncontradas=0;
        
        iniciarJuego();
    }
    
    @Override
    public void iniciarJuego(){
        List<Carta> listaCartas=new ArrayList<>();
        String[] pokemones={
    }
    
    try{
        ImageIcon Detras= cargarImagen();
        
        for (int i = 0; i < pokemons.length; i++) {
            String nombre=pokemones[i];
            ImageIcon Frente= cargarImagen();
            
            if(i%2==0){
                listaCartas.add(new CartaEstandar(nombre, Frente, Detras));
                listaCartas.add(new CartaEstandar(nombre,Frente,Detras));
                
            }else{
                listaCartas.add(new CartaEspecial(nombre,Frente, Detras));
                listaCartas.add(new CartaEspecial(nombre, Frente,Detras));
            }
        }
            
        }
    }            
}
