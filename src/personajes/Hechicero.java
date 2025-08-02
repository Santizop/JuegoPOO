/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personajes;

/**
 *
 * @author psant
 */
public class Hechicero extends Personaje {
    
    public Hechicero(String nombre){
        super(nombre, 60, 35);
    }
    
    @Override
    public void atacar(Personaje enemigo){
        System.out.println("El poderoso " + nombre + " ataca con una gran Explosion Arcana");
        enemigo.recibirDanio(ataque);
    }
}
