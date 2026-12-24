package repository.dao;

import config.DatabaseConnection;
import domain.Aircraft;
import domain.Flight;
import domain.Reservation;
import domain.User;
import exception.DataAccessException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.Timestamp;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class ReservationDaoJdbcImpl implements ReservationDao 
{

    // 1. Patrón Singleton
    private static ReservationDaoJdbcImpl instance;

    private ReservationDaoJdbcImpl() 
    {
    }

    public static ReservationDaoJdbcImpl getInstance() 
    {
        if (instance == null) 
        {
            instance = new ReservationDaoJdbcImpl();
        }
        return instance;
    
    }

    @Override
    public void save(Reservation reservation) {
        String sql = "INSERT INTO reservations (service_id, user_id, reservation_date) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, reservation.getService().getId().toString());
            stmt.setString(2, reservation.getOwner().getId().toString());
            stmt.setTimestamp(3, Timestamp.from(reservation.getDate()));

            stmt.executeUpdate();

        } catch (SQLException e) {
            throw new DataAccessException("Error al guardar la reserva en la base de datos", e);
        }
    }

    @Override
    public List<Reservation> findByUser(User user) {
        String sql = """
                SELECT r.id AS reservation_id,
                       r.reservation_date,
                       f.id AS flight_id,
                       f.number,
                       f.company,
                       f.aircraft_name,
                       f.liters_per_km,
                       f.length
                FROM reservations r
                INNER JOIN flights f ON r.service_id = f.id
                WHERE r.user_id = ?
                """;

        List<Reservation> reservations = new ArrayList<>();

        try (Connection conn = DatabaseConnection.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, user.getId().toString());

            try (ResultSet rs = stmt.executeQuery()) {
                while (rs.next()) {
                    // 1. Reconstruir Aircraft
                    String aircraftName = rs.getString("aircraft_name");
                    Double litersPerKm = rs.getObject("liters_per_km", Double.class);
                    Aircraft aircraft = (aircraftName != null)
                            ? new Aircraft(null, aircraftName, litersPerKm)
                            : null;

                    // 2. Reconstruir Flight
                    UUID flightId = UUID.fromString(rs.getString("flight_id"));
                    String company = rs.getString("company");
                    String number = rs.getString("number");
                    double length = rs.getDouble("length");
                    Flight flight = new Flight(flightId, company, number, aircraft, null, null, length);

                    // 3. Reconstruir Reservation usando tu propio Builder
                    long rawResId = rs.getLong("reservation_id");
                    UUID reservationId = new UUID(rawResId, 0L);
                    Instant date = rs.getTimestamp("reservation_date").toInstant();

                    Reservation reservation = new Reservation.Builder()
                            .setId(reservationId)
                            .setService(flight)
                            .setOwner(user)
                            .setDate(date)
                            .build();

                    reservations.add(reservation);
                }
            }

            return reservations;

        } catch (SQLException e) {
            throw new DataAccessException("Error al consultar las reservas del usuario: " + user.getUsername(), e);
        }
    }
}