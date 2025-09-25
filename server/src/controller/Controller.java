/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package controller;

import forme.ServerskaForma;
import java.util.ArrayList;
import java.util.List;
import model.Slovo;
import server.ObradaKlijentskihZahteva;

/**
 *
 * @author Jovana
 */
public class Controller {
    private static Controller instance;
    private String[] reci = {"BLUZA","VRATA","MACKA","PETAO","TORBA"};
    private List<ObradaKlijentskihZahteva> lista = new ArrayList<>();
    private String izabranarec;
    private int brIgraca=0;
    private ServerskaForma sf;
    
    private Controller() {
    }
    
    public static Controller getInstance(){
        if(instance==null)
            instance=new Controller();
        return instance;
    }

    public void setSf(ServerskaForma sf) {
        this.sf = sf;
    }
    

    public String izgenerisiRec() {
        //indeks od 0 do 4 
        int index = (int) Math.round(Math.random()*4);
        if(index>4){
            System.out.println("INDEX PREKO 4");
        }
        izabranarec=reci[index];
        return reci[index];
    }

    public List<ObradaKlijentskihZahteva> getLista() {
        return lista;
    }

    public List<Slovo> pogodiSlovo(Slovo s) {
        List<Slovo> slova = new ArrayList<>();
        for (int i = 0; i < 5; i++) {
            if(izabranarec.charAt(i)==s.getSlovo()){
                Slovo sl = new Slovo(s.getSlovo(), i);
                slova.add(sl);
            }
        }
        return slova;
    }

    public int generisiBrojIgraca() {
        return ++brIgraca;
    }

    public void osveziLabeleIgracaNaServeru() {
        int ig1_pokusaj=lista.get(0).getBrPokusaja();
        int ig2_pokusaj=lista.get(1).getBrPokusaja();
        int ig1_pogodak=lista.get(0).getBrPogodjenih();
        int ig2_pogodak=lista.get(1).getBrPogodjenih();
        sf.osveziLabele(ig1_pogodak,ig1_pokusaj,ig2_pogodak,ig2_pokusaj);
        //vidi da li je kraj igre i ko je pobedio
        String kraj="";
        if(ig1_pokusaj==10 && ig2_pokusaj==10){
            //pobedio je racunar
            kraj="RACUNAR";
        }else if(ig1_pogodak==5){
            kraj="IGRAC_1";
        }else if(ig2_pogodak==5){
            kraj="IGRAC_2";
        }
        else if(ig1_pogodak+ig2_pogodak==5){
            if(ig1_pogodak>ig2_pogodak){
                kraj = "IGRAC_1";
            }else{
                kraj ="IGRAC_2";
            }
        }
        if(!kraj.equals("")){
            for (ObradaKlijentskihZahteva nit : lista) {
                nit.krajIgre(kraj);
            }
            sf.krajIgre(kraj);
        }
    }

    public void pokreniIgru() {
        for (ObradaKlijentskihZahteva nit : lista) {
            nit.pocelaIgra();
        }
    }

    
    
}
