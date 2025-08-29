/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package relasi;

/**
 *
 * @author Rumah Laptop
 */
public class Matakuliah {
    public String namaMk;
    public int sks;
    
    public Matakuliah(){
    }
    public Matakuliah(String na, int sk){
        namaMk = na;
        sks = sk;
    }
    
    public void tampilData(){
        System.out.println("Nama MK ="+namaMk);
        System.out.println("SKS = "+sks);
    }
}
