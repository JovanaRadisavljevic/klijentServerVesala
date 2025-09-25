/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package komunikaicja;

import forme.KlijentskaForma;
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
public class Komunikacija extends Thread{
    private Socket s;
    private static Komunikacija instance;
    private KlijentskaForma kf;

    public Komunikacija() {
        try {
            s=new Socket("localhost", 9000);
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public static  Komunikacija getInstance(){
        if(instance == null)
            instance=new Komunikacija();
        return instance;
    }

    public void setKf(KlijentskaForma kf) {
        this.kf = kf;
    }
    

    @Override
    public void run() {
        while (true) {            
            ServerskiOdgovor so = primiOdgovor();
            switch (so.getOperacija()) {
                case operacije.Operacije.POGODI_SLOVO:
                    ///odg za pogodi slovo
                    kf.odgovorPogodiSlovo((List<Slovo>)so.getParametar());
                    break;
                case operacije.Operacije.DRUGI_IGRAC_POKSUAJ:
                    kf.odgovorDrugiIgracPokusaj((List<Slovo>)so.getParametar());
                    break;
                case operacije.Operacije.POCELA_IGRA:
                    kf.pocelaIgra();
                    break;
                case operacije.Operacije.KRAJ_IGRE:
                    kf.krajIgre((String)so.getParametar());
                    break;
                default:
                    throw new AssertionError();
            }
        }
    }
    public void posaljiZahtev(KlijenstkiZahtev kz){
        try {
            ObjectOutputStream oos = new ObjectOutputStream(s.getOutputStream());
            oos.writeObject(kz);
            oos.flush();
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
    }
    public ServerskiOdgovor primiOdgovor(){
        try {
            ObjectInputStream ois = new ObjectInputStream(s.getInputStream());
            return (ServerskiOdgovor) ois.readObject();
        } catch (IOException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        } catch (ClassNotFoundException ex) {
            Logger.getLogger(Komunikacija.class.getName()).log(Level.SEVERE, null, ex);
        }
        return null;
    }
    
}
