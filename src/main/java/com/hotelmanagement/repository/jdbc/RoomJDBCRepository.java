package com.hotelmanagement.repository.jdbc;

import com.hotelmanagement.config.DBConnection;
import com.hotelmanagement.exception.DataAccessException;
import com.hotelmanagement.model.entity.Room;
import com.hotelmanagement.model.entity.RoomStatus;
import com.hotelmanagement.model.entity.RoomType;
import com.hotelmanagement.repository.RoomRepository;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class RoomJDBCRepository
        implements RoomRepository {

    @Override
    public void save(Room room) {

        String sql = """
                INSERT INTO rooms
                (room_number,
                 room_type,
                 price_per_night,
                 status)
                VALUES (?, ?, ?, ?)
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, room.getRoomNumber());
            preparedStatement.setString(2, room.getRoomType().name());
            preparedStatement.setBigDecimal(3, room.getPrice());
            preparedStatement.setString(4, room.getStatus().name());
            preparedStatement.executeUpdate();

        } catch (SQLException e) {
            e.printStackTrace();
            throw new DataAccessException("Failed to save room", e);
        }
    }

    @Override
    public Optional<Room> findById(Long roomId) {

        String sql = """
                SELECT *
                FROM rooms
                WHERE room_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setLong(1, roomId);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return Optional.of(mapResultSet(resultSet));
            }

        } catch (SQLException e) {
            throw new DataAccessException("Failed to fetch room", e);
        }
        return Optional.empty();
    }

    @Override
    public Optional<Room> findByRoomNumber(String roomNumber) {

        String sql = """
                SELECT *
                FROM rooms
                WHERE room_number = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, roomNumber);
            ResultSet resultSet = preparedStatement.executeQuery();

            if (resultSet.next()) {
                return Optional.of(mapResultSet(resultSet));
            }

        } catch (SQLException e) {
            throw new DataAccessException("Failed to fetch room", e);
        }

        return Optional.empty();
    }

    @Override
    public List<Room> findAll() {

        List<Room> rooms = new ArrayList<>();
        String sql = """
                SELECT *
                FROM rooms
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                rooms.add(mapResultSet(resultSet));
            }

        } catch (SQLException e) {

            throw new DataAccessException("Failed to fetch rooms", e);
        }

        return rooms;
    }

    @Override
    public List<Room> findByStatus(RoomStatus status) {

        List<Room> rooms = new ArrayList<>();

        String sql = """
                SELECT *
                FROM rooms
                WHERE status = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, status.name());
            ResultSet resultSet = preparedStatement.executeQuery();

            while (resultSet.next()) {
                rooms.add(mapResultSet(resultSet));
            }

        } catch (SQLException e) {

            throw new DataAccessException("Failed to fetch rooms by status", e);
        }

        return rooms;
    }

    @Override
    public void update(Room room) {

        String sql = """
                UPDATE rooms
                SET room_number = ?,
                    room_type = ?,
                    price_per_night = ?,
                    status = ?
                WHERE room_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();

             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setString(1, room.getRoomNumber());
            preparedStatement.setString(2, room.getRoomType().name());
            preparedStatement.setBigDecimal(3, room.getPrice());
            preparedStatement.setString(4, room.getStatus().name());
            preparedStatement.setLong(5, room.getRoomId());
            preparedStatement.executeUpdate();

        } catch (SQLException e) {

            throw new DataAccessException("Failed to update room", e);
        }
    }

    @Override
    public void delete(Long roomId) {

        String sql = """
                DELETE FROM rooms
                WHERE room_id = ?
                """;

        try (Connection connection = DBConnection.getConnection();
             PreparedStatement preparedStatement = connection.prepareStatement(sql)) {

            preparedStatement.setLong(1, roomId);
            preparedStatement.executeUpdate();

        } catch (SQLException e) {

            throw new DataAccessException("Failed to delete room", e);
        }
    }

    private Room mapResultSet(ResultSet resultSet) throws SQLException {

        Room room = new Room();
        room.setRoomId(resultSet.getLong("room_id"));
        room.setRoomNumber(resultSet.getString("room_number"));
        room.setRoomType(RoomType.valueOf(resultSet.getString("room_type")));
        room.setPrice(resultSet.getBigDecimal("price_per_night"));
        room.setStatus(RoomStatus.valueOf(resultSet.getString("status")));
        return room;
    }
}