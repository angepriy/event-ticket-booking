package com.example.event_ticket_booking.repository;


import com.example.event_ticket_booking.entity.Event;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

public interface EventRepository extends JpaRepository<Event,Long> {
    @Query("""
            SELECT e FROM Event e
            WHERE (:name IS NULL
                   OR LOWER(e.name) LIKE LOWER(CONCAT('%', :name, '%')))
            AND (:place IS NULL
                   OR LOWER(e.place) LIKE LOWER(CONCAT('%', :place, '%')))
            """)
    Page<Event> searchEvents(
            @Param("name") String name,
            @Param("place") String place,
            Pageable pageable
    );
}
