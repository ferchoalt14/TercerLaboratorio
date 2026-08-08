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
import java.util.HashSet;
import java.util.List;
import java.util.Random;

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
        String[] pokemones={"Pikachu","Gardevoir","Tyranitar","Charizard","Gengar","Gyarados","Mimikyu","Garchomp","Metagross","Hydreigon","Lucario","Aegislash","Dragapult","Ceruledge","Scyther",
            "Aggron","Volcarona","Urshifu"
    };
             
    try{
        ImageIcon Detras= cargarImagen("/imagenesPokemon/back.png");
        
        for (int i = 0; i < pokemones.length; i++) {
            String nombre=pokemones[i];
            ImageIcon Frente= cargarImagen("/imagenesPokemon/"+nombre+ ".png");
            
            if(i%2==0){
                listaCartas.add(new CartaNormal(nombre, Frente, Detras));
                listaCartas.add(new CartaNormal(nombre,Frente,Detras));
                
            }else{
                listaCartas.add(new CartaEspecial(nombre,Frente, Detras));
                listaCartas.add(new CartaEspecial(nombre, Frente,Detras));
            }
            
        }
        this.cartas = listaCartas.toArray(new Carta[0]);
        mezclarCartas(this.cartas);
        } catch (Exception e){
            JOptionPane.showMessageDialog(null, "Error cargando imagenes: "+ e.getMessage(), "Error de Archivo", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    private ImageIcon cargarImagen(String rutaImg) throws Exception{
        java.net.URL imgURL= getClass().getResource(rutaImg);
        if (imgURL !=null){
            return new ImageIcon(imgURL);
        }else{
            throw new Exception ("No se encontro: " + rutaImg);
        }
    }
    @Override
    public boolean checkPareja(Carta primera, Carta segunda){
        if (primera.esPareja(segunda)){
            primera.setEmparejada(true);
            segunda.setEmparejada(true);
            jugadorActual.incrementarAciertos();
            parejasEncontradas++;
            
            if (parejasEncontradas==parejas_totales){
                finalizarJuego();
            }
            return true;
        }else {
            primera.ocultar();
            segunda.ocultar();
            cambiarTurno();
            return false;
        }
    }
    @Override
    public void cambiarTurno(){
       if (jugadorActual==jugador1){
           jugadorActual= jugador2;
       }else{
           jugadorActual=jugador1;
       }
    }
    @Override
    public void finalizarJuego(){
        String mensaje;
        
    if (jugador1.getAciertos() > jugador2.getAciertos()){
        mensaje="Ganador: "+jugador1.getNombre() + " con " +jugador1.getAciertos() +" aciertos";
    }else if (jugador2.getAciertos()> jugador1.getAciertos()){
        mensaje= "Ganador: "+jugador2.getNombre() + " con "+jugador2.getAciertos() +" aciertos";
    }else{
        mensaje=" Hubo un empate entre ambos jugadores";
    }
    JOptionPane.showMessageDialog(null,mensaje," Fin de partida ",JOptionPane.INFORMATION_MESSAGE);
    }
    public Carta getCarta(int index){
        try{
            return cartas[index];
        }catch(ArrayIndexOutOfBoundsException e){
            JOptionPane.showMessageDialog(null, "posicion de carta es invalida");
            return null;
        }
    }
    @Override
    public Jugador getJugadorActual(){
        return jugadorActual;
    }
    public Jugador getJugador1(){
        return jugador1;
    }
    public Jugador getJugador2(){
        return jugador2;
    }
    public void mezclarCartas (Carta[] cartas){
    Random rand = new Random();
    
    for (int i = 0; i < 100; i++) {
        int pos1 = rand.nextInt(cartas.length); 
        int pos2 = rand.nextInt(cartas.length); 

        Carta temp = cartas[pos1];
        cartas[pos1] = cartas[pos2];
        cartas[pos2] = temp;
        }
    }
}
