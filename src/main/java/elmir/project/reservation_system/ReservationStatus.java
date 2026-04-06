package elmir.project.reservation_system;

public enum ReservationStatus {
    PENDING, //только создалось ( не подтвердили )
    APPROVED, //подтвердили точно (нету пересечений ошибок)
    CANCELLED //отменили

}
