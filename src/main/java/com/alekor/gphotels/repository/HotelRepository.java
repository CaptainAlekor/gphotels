package com.alekor.gphotels.repository;

import com.alekor.gphotels.entity.Hotel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelRepository extends JpaRepository<Hotel, Long> {

    @Query("SELECT h FROM Hotel h " +
        "WHERE (:name IS NULL OR LOWER(h.name) LIKE LOWER(CONCAT('%', :name, '%'))) " +
        "AND (:brand IS NULL OR LOWER(h.brand) = LOWER(:brand)) " +
        "AND (:city IS NULL OR LOWER(h.address.city) = LOWER(:city)) " +
        "AND (:country IS NULL OR LOWER(h.address.country) = LOWER(:country)) " +
        "AND (:amenities IS NULL OR h.id IN (SELECT h2.id FROM Hotel h2 JOIN h2.amenities ha WHERE ha IN :amenities GROUP BY h2.id HAVING COUNT(DISTINCT ha) >= :amenitiesSize))")
    List<Hotel> search(
        @Param("name") String name,
        @Param("brand") String brand,
        @Param("city") String city,
        @Param("country") String country,
        @Param("amenities") List<String> amenities,
        @Param("amenitiesSize") long amenitiesSize
    );

    @Query("SELECT h.brand, COUNT(h) FROM Hotel h GROUP BY h.brand")
    List<Object[]> countByBrand();

    @Query("SELECT h.address.city, COUNT(h) FROM Hotel h GROUP BY h.address.city")
    List<Object[]> countByCity();

    @Query("SELECT h.address.country, COUNT(h) FROM Hotel h GROUP BY h.address.country")
    List<Object[]> countByCountry();

    @Query("SELECT a, COUNT(DISTINCT h.id) FROM Hotel h JOIN h.amenities a GROUP BY a")
    List<Object[]> countByAmenities();
}
