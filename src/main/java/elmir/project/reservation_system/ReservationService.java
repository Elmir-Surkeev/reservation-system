package elmir.project.reservation_system;


import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.logging.Logger;

@Service
public class ReservationService {

    private final Map<Long, Reservation> reservationMap = Map.of(
            1L, new Reservation(1L, 1,
            323, LocalDate.now(),
            LocalDate.now().plusDays(1), ReservationStatus.APPROVED),

            2L, new Reservation(2L, 2,
            23, LocalDate.now(),
            LocalDate.now().plusDays(1), ReservationStatus.APPROVED),

            3L, new Reservation(3L, 3,
            532, LocalDate.now(),
            LocalDate.now().plusDays(32), ReservationStatus.APPROVED)

    );

    public Reservation getReservationById(Long id){
        if (!reservationMap.containsKey(id)){
            throw new NoSuchElementException();
        }
        return reservationMap.get(id);
    }

    public List<Reservation> getAllReservation(){
        return reservationMap.values().stream().toList();
    }
}
