/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package relasi;

/**
 *
 * @author Rumah Laptop
 */
public class Laptop {
    public Stirng merk;
    public Processor proc;
    
    public Laptop(){
    }
    
    public Laptop(String me, Proccesor pr){
        merk = me;
        proc = pr;
    }
    
    public void tampilData(){
        System.out.println("Merk Laptop ="+merk);
        proc.tampilData();
    }
}
