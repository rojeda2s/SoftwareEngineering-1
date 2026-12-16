package org.hbrs.se1.ws26.exercises.uebung8;

public class ReiseAnbieterAdapter {

    private ReiseAnbieter anbieter;

    public ReiseAnbieterAdapter(ReiseAnbieter anbieter) {this.anbieter = anbieter;}
    public SuchErgebnis suche(SuchAuftrag auftrag){
        QueryObject query = transformAuftrag(auftrag);
        QueryResult result = anbieter.executeQuery(query);
        SuchErgebnis ergebnis = transformErgebnis(result);
        return ergebnis;
    }
    private QueryObject transformAuftrag(SuchAuftrag auftrag){
        //theoretisches transform
        return null;
    }
    private SuchErgebnis transformErgebnis(QueryResult result){
        //theoretisches transform
        return null;
    }
}
