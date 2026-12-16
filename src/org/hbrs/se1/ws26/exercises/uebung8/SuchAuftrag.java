package org.hbrs.se1.ws26.exercises.uebung8;
import java.util.Date;
public class SuchAuftrag {
    private String reiseziel;
    private Date anreise;
    private Date abreise;
    private int personenanzahl;

    public SuchAuftrag(String reiseziel, Date anreise, Date abreise, int personenanzahl) {
        this.reiseziel = reiseziel;
        this.anreise = anreise;
        this.abreise = abreise;
        this.personenanzahl = personenanzahl;
    }
    public String getReiseziel() {
        return reiseziel;
    }
    public Date getAnreise() {
        return anreise;
    }
    public Date getAbreise() {
        return abreise;
    }
    public int getPersonenanzahl() {
        return personenanzahl;
    }
}
