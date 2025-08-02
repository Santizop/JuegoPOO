/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package personajes;

/**
 *
 * @author psant
 */
public class Necromante extends Personaje {
    public Necromante(String nombre){
        super(nombre, 65, 40);
    }
    
    @Override
    public  void atacar(Personaje enemigo){
        System.out.println("El temible: " + nombre + " ataca invocando esqueletos");
        enemigo.recibirDanio(ataque);
    }
    
}
