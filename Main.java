/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package relasi;

/**
 *
 * @author Rumah Laptop
 */
public class Main {
    public static void main(String[] argv){
        Proccesor p = new Proccesor("Intel P4", 3, 1.8);
        Laptop l = new Laptop("Thosiba", p);
        l.tampilData();
        
        //contoh lain membuat objek
        Laptop l1 = new Laptop("HP", new Proccesor("AMD Turian", 2.2, 1.6));
        l1.tampilData();
    }
}
