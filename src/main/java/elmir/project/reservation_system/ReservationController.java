package elmir.project.reservation_system;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;
import java.util.logging.Logger;

@RestController
public class ReservationController {

    private static final Logger logger = Logger.getLogger(RestController.class.getName());

    private final ReservationService reservationService;

    @Autowired
    public ReservationController(ReservationService reservationService) {
        this.reservationService = reservationService;
    }

    @GetMapping("/{id}")
    public Reservation getReservationById(
            @PathVariable("id") long id
    ){
        logger.info("метод вызова по ИДЕНТИФИКАТОРУ вызвался" + id);
        return reservationService.getReservationById(id);
    }

    @GetMapping()
    public List<Reservation> getAllReservation(){
        logger.info("метод вызовал ВСЕХ вызвался");
        return reservationService.getAllReservation();
    }
}
