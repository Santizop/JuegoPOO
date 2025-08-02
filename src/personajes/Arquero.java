/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personajes;

/**
 *
 * @author psant
 */
public class Arquero extends Personaje {
    
    public Arquero(String nombre){
        super(nombre, 55, 40);
    }
    
    @Override
    public void atacar(Personaje enemigo) {
        System.out.println(nombre + " Lanza flechas explosivas con su poderoso arco.");
        enemigo.recibirDanio(ataque);
    }
}
