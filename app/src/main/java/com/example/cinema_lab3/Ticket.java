package com.example.cinema_lab3;
import androidx.room.*;
import androidx.room.PrimaryKey;

@Entity(tableName = "tickets")
public class Ticket
{
    @PrimaryKey(autoGenerate = true)
    private int id;
    @ColumnInfo(name = "movieTitle")
    private String movieTitle;
    @ColumnInfo(name = "rowNumber")
    private int rowNumber;
    @ColumnInfo(name = "seatNumber")
    private int seatNumber;
    @ColumnInfo(name = "price")
    private double price;
    @ColumnInfo(name = "customerName")
    private String customerName;

    public Ticket(String movieTitle, int rowNumber, int seatNumber, double price, String customerName) {
        this.movieTitle = movieTitle;
        this.rowNumber = rowNumber;
        this.seatNumber = seatNumber;
        this.price = price;
        this.customerName = customerName;
    }

    public int getId() { return id; }
    public String getMovieTitle() { return movieTitle; }
    public int getRowNumber() { return rowNumber; }
    public int getSeatNumber() { return seatNumber; }
    public double getPrice() { return price; }
    public String getCustomerName() { return customerName; }

    public void setId(int id) { this.id = id; }
    public void setMovieTitle(String movieTitle) { this.movieTitle = movieTitle; }
    public void setRowNumber(int rowNumber) { this.rowNumber = rowNumber; }
    public void setSeatNumber(int seatNumber) { this.seatNumber = seatNumber; }
    public void setPrice(double price) { this.price = price; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }
}