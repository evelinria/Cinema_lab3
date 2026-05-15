package com.example.cinema_lab3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class TicketFormActivity extends AppCompatActivity {
    private EditText etMovieTitle, etRowNumber, etSeatNumber, etPrice, etCustomerName;
    private Button btnSave;
    private AppDatabase db;
    private Ticket existingTicket = null;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_ticket_form);

        db = AppDatabase.getInstance(this);

        etMovieTitle   = findViewById(R.id.etMovieTitle);
        etRowNumber    = findViewById(R.id.etRowNumber);
        etSeatNumber   = findViewById(R.id.etSeatNumber);
        etPrice        = findViewById(R.id.etPrice);
        etCustomerName = findViewById(R.id.etCustomerName);
        btnSave        = findViewById(R.id.btnSave);

        int ticketId = getIntent().getIntExtra("ticketId", -1);
        if (ticketId != -1) {
            try {
                existingTicket = db.ticketDao().getById(ticketId);
                if (existingTicket != null) {
                    populateFields(existingTicket);
                    setTitle("Редагування квитка");
                }
            } catch (Exception e) {
                Toast.makeText(this, "Помилка в опрацюванні запиту", Toast.LENGTH_SHORT).show();
                finish();
            }
        } else {
            setTitle("Новий квиток");
        }
        btnSave.setOnClickListener(v -> saveTicket());
    }

    private void populateFields(Ticket t) {
        etMovieTitle.setText(t.getMovieTitle());
        etRowNumber.setText(String.valueOf(t.getRowNumber()));
        etSeatNumber.setText(String.valueOf(t.getSeatNumber()));
        etPrice.setText(String.valueOf(t.getPrice()));
        etCustomerName.setText(t.getCustomerName());
    }

    private void saveTicket() {
        String movieTitle   = etMovieTitle.getText().toString().trim();
        String rowNumberStr = etRowNumber.getText().toString().trim();
        String seatNumberStr = etSeatNumber.getText().toString().trim();
        String priceStr     = etPrice.getText().toString().trim();
        String customerName = etCustomerName.getText().toString().trim();

        if (movieTitle.isEmpty() || rowNumberStr.isEmpty() || seatNumberStr.isEmpty()
                || priceStr.isEmpty() || customerName.isEmpty()) {
            Toast.makeText(this, "Заповніть усі поля", Toast.LENGTH_SHORT).show();
            return;
        }

        double price;
        int rowNumber;
        int seatNumber;

        try {
            price = Double.parseDouble(priceStr);
            if (price < 0) throw new NumberFormatException();

            rowNumber = Integer.parseInt(rowNumberStr);
            seatNumber = Integer.parseInt(seatNumberStr);

            if (rowNumber <=0 || seatNumber <= 0) {
                Toast.makeText(this, "Номер ряду та місця мають бути більшими за 0", Toast.LENGTH_SHORT).show();
                return;
            }
        } catch (NumberFormatException e) {
            Toast.makeText(this, "Помилка в опрацюванні запиту", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            if (existingTicket == null) {
                int count = db.ticketDao().countByRowAndSeat(rowNumber, seatNumber, movieTitle);
                if (count > 0) {
                    Toast.makeText(this, "Квиток на ряд " + rowNumber + ", місце " + seatNumber + " вже існує", Toast.LENGTH_SHORT).show();
                    return;
                }
                Ticket newTicket = new Ticket(movieTitle, rowNumber, seatNumber, price, customerName);
                db.ticketDao().insert(newTicket);
                Toast.makeText(this, "Квиток додано", Toast.LENGTH_SHORT).show();

            } else {
                existingTicket.setMovieTitle(movieTitle);
                existingTicket.setRowNumber(rowNumber);
                existingTicket.setSeatNumber(seatNumber);
                existingTicket.setPrice(price);
                existingTicket.setCustomerName(customerName);
                db.ticketDao().update(existingTicket);
                Toast.makeText(this, "Квиток оновлено", Toast.LENGTH_SHORT).show();
            }
            finish();
        } catch (Exception e) {
            Toast.makeText(this, "Помилка в опрацюванні запиту", Toast.LENGTH_SHORT).show();
        }
    }
}