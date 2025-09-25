/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package server;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.net.Socket;
import java.util.List;
import java.util.logging.Level;
import java.util.logging.Logger;
import model.Slovo;
import transfer.KlijenstkiZahtev;
import transfer.ServerskiOdgovor;

/**
 *
 * @author Jovana
 */
public class ObradaKlijentskihZahteva extends Thread {
    private Socket s;
    private int brPogodjenih;
    private int brPokusaja; 
    private int brojIgraca=controller.Controller.getInstance().generisiBrojIgraca();

    public ObradaKlijentskihZahteva(Socket s) {
        this.s = s;
    }
    
    @Override
    public void run() {
        while (true) {            
            KlijenstkiZahtev kz = primiZahtev();
            ServerskiOdgovor so = new ServerskiOdgovor();
            switch (kz.getOperacija()) {
                case operacije.Operacije.POGODI_SLOVO:
                    Slovo s = (Slovo) kz.getParametar();
                    List<Slovo> slova = controller.Controller.getInstance().pogodiSlovo(s);
                    so.setOperacija(operacije.Operacije.POGODI_SLOVO);
                    so.setParametar(slova);
                    brPogodjenih += slova.size();
                    if(slova.isEmpty()){
                        //onda drugom posalji listu sa ovim promasenim prvim slovom s
                        slova.add(s);
                    }
                    //ako ima elementa onda drugom posalji ta slova
                    for (ObradaKlijentskihZahteva nit : controller.Controller.getInstance().getLista()) {
                            if(nit.getBrojIgraca()!=brojIgraca){
                               nit.obavestiDrugiKlijentPokusaj(slova);
                            }
                    } 
                    ++brPokusaja;
                    controller.Controller.getInstance().osveziLabeleIgracaNaServeru();
                    break;
                default:
                    throw new AssertionError();
            }
            posaljiOdgovor(so);
        }
    }

    public int getBrojIgraca() {
        return brojIgraca;
    }

    public int getBrPogodjenih() {
        return brPogodjenih;
    }

    public int getBrPokusaja() {
        return brPokusaja;
    }
    
    

    private KlijenstkiZahtev primiZahtev() {
        try {
            ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
            return (KlijenstkiZahtev) ois.readObject();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }

    private void posaljiOdgovor(ServerskiOdgovor so) {
        try {
            ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());
            oos.writeObject(so);
            oos.flush();
        } catch (IOException ex) {
            Logger.getLogger(ObradaKlijentskihZahteva.class.getName()).log(Level.SEVERE, null, ex);
        }
    }

    private void obavestiDrugiKlijentPokusaj(List<Slovo> slova) {
        ServerskiOdgovor so = new ServerskiOdgovor(slova, operacije.Operacije.DRUGI_IGRAC_POKSUAJ);
        posaljiOdgovor(so);
    }

    public void pocelaIgra() {
        ServerskiOdgovor so = new ServerskiOdgovor(null, operacije.Operacije.POCELA_IGRA);
        posaljiOdgovor(so);
    }

    public void krajIgre(String kraj) {
        ServerskiOdgovor so = new ServerskiOdgovor(kraj, operacije.Operacije.KRAJ_IGRE);
        posaljiOdgovor(so);
    }

    
}
