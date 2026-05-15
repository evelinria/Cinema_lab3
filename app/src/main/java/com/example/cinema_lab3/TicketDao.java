package com.example.cinema_lab3;

import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

@Dao
public interface TicketDao {
    @Insert
    void insert(Ticket ticket);
    @Query("SELECT * FROM tickets ORDER BY id ASC")
    List<Ticket> getAll();
    @Query("SELECT * FROM tickets WHERE id = :id LIMIT 1")
    Ticket getById(int id);
    @Query("SELECT COUNT(*) FROM tickets WHERE rowNumber = :rowNumber AND seatNumber = :seatNumber AND movieTitle = :movieTitle")
    int countByRowAndSeat(int rowNumber, int seatNumber, String movieTitle);
    @Update
    void update(Ticket ticket);
    @Delete
    void delete(Ticket ticket);
}