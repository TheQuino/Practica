package repository.dao;

import config.DatabaseConnection;
import domain.Aircraft;
import domain.Flight;
import exception.DataAccessException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.UUID;

public class FlightDaoJdbcImpl implements FlightDao 
{

    private static FlightDaoJdbcImpl instance;

    private FlightDaoJdbcImpl() 
    {

    }

    public static synchronized FlightDaoJdbcImpl getInstance() 
    {
        if (instance == null) 
        {
            instance = new FlightDaoJdbcImpl();
        }
        return instance;
    }

    @Override
    public Optional<Flight> findByNumber(String number) 
    {
        String sql = "SELECT id, number, company, aircraft_name, liters_per_km, length FROM flights WHERE UPPER(number) = UPPER(?)";

        try (Connection conn = DatabaseConnection.getConnection();PreparedStatement stmt = conn.prepareStatement(sql)) 
        {

            stmt.setString(1, number);

            try (ResultSet rs = stmt.executeQuery()) 
            {
                if (rs.next())
                {
                    String aircraftName = rs.getString("aircraft_name");
                    Double litersPerKm = rs.getObject("liters_per_km", Double.class);
                    Aircraft aircraft = (aircraftName != null) 
                            ? new Aircraft(null, aircraftName, litersPerKm) 
                            : null;

                    UUID id = UUID.fromString(rs.getString("id"));
                    String company = rs.getString("company");
                    String flightNumber = rs.getString("number");
                    double length = rs.getDouble("length");

                    Flight flight = new Flight(id, company, flightNumber, aircraft, null, null, length);

                    return Optional.of(flight);
                }
                return Optional.empty();
            }
        } catch (SQLException e) 
        {
            throw new DataAccessException("Error al consultar vuelo por número: " + number, e);
        }
    }
}