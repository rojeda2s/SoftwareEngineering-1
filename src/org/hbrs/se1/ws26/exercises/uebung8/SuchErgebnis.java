package org.hbrs.se1.ws26.exercises.uebung8;
import java.util.List;

public class SuchErgebnis {
    private List<String> hotels;

    public SuchErgebnis(List<String> hotels) {
        this.hotels = hotels;
    }
    public List<String> getHotels() {
        return hotels;
    }
    public void setHotels(List<String> hotels) {
        this.hotels = hotels;
    }
}
