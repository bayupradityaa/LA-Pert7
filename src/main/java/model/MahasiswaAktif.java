/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package model;


public class MahasiswaAktif extends Mahasiswa{
    
    public MahasiswaAktif(String nama, String npm){
        super(nama, npm);
    }
    
    @Override
    public void tampilkanStatus(){
        System.out.println("Status: Mahasiswa Aktif");
    }
}
