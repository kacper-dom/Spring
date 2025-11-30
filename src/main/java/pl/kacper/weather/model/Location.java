package pl.kacper.weather.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
public class Location {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String country;

    private String city;

    @OneToMany(mappedBy = "location", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Meteo> meteoData = new ArrayList<>();

    public Location() {
    }

    public Location(String country, String city) {
        this.country = country;
        this.city = city;
    }

    public Long getId() {
        return id;
    }

    public String getCountry() {
        return country;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    public String getCity() {
        return city;
    }

    public void setCity(String city) {
        this.city = city;
    }

    public List<Meteo> getMeteoData() {
        return meteoData;
    }

    public void setMeteoData(List<Meteo> meteoData) {
        this.meteoData = meteoData;
    }

    public void addMeteo(Meteo meteo) {
        meteoData.add(meteo);
        meteo.setLocation(this);
    }

    public void removeMeteo(Meteo meteo) {
        meteoData.remove(meteo);
        meteo.setLocation(null);
    }
}
