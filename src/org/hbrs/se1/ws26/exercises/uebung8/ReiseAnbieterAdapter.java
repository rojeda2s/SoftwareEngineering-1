package org.hbrs.se1.ws26.exercises.uebung8;

public class ReiseAnbieterAdapter {

    private ReiseAnbieter anbieter;

    public ReiseAnbieterAdapter(ReiseAnbieter a) {this.anbieter = a;}
    public SuchErgebnis suche(SuchAuftrag auftrag){
        QueryObject query = transformAuftrag(auftrag);
        QueryResult result = anbieter.executeQuery(query);
        SuchErgebnis ergebnis = transformErgebnis(result);
        return ergebnis;
    }
    private QueryObject transformAuftrag(SuchAuftrag auft){
        //theoretisches transform
        return null;
    }
    private SuchErgebnis transformErgebnis(QueryResult res){
        //theoretisches transform
        return null;
    }
}
