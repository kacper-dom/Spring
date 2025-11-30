package pl.kacper.weather.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.rest.core.annotation.RepositoryRestResource;
import org.springframework.format.annotation.DateTimeFormat;
import pl.kacper.weather.model.Meteo;

import java.util.Date;

@RepositoryRestResource
public interface MeteoRepository extends JpaRepository<Meteo, Long> {

    // dane pogodowe nowsze/równe podanej dacie dla lokalizacji o danym mieście
    Page<Meteo> findByDateGreaterThanEqualAndLocation_City(
            @DateTimeFormat(pattern = "yyyy-MM-dd") Date date,
            String city,
            Pageable pageable
    );
}
