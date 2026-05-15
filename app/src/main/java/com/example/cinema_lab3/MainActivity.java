package com.example.cinema_lab3;
import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.List;

public class MainActivity extends AppCompatActivity {

    private ListView listView;
    private Button btnAdd;
    private AppDatabase db;
    private List<Ticket> tickets;
    private ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        db = AppDatabase.getInstance(this);

        listView = findViewById(R.id.listView);
        btnAdd = findViewById(R.id.btnAdd);

        btnAdd.setOnClickListener(v -> {
            Intent intent = new Intent(this, TicketFormActivity.class);
            startActivity(intent);
        });
        listView.setOnItemClickListener((parent, view, position, id) -> {
            Ticket selected = tickets.get(position);
            Intent intent = new Intent(this, TicketFormActivity.class);
            intent.putExtra("ticketId", selected.getId());
            startActivity(intent);
        });
        listView.setOnItemLongClickListener((parent, view, position, id) -> {
            Ticket selected = tickets.get(position);
            new AlertDialog.Builder(this)
                    .setTitle("Видалення")
                    .setMessage("Видалити квиток на \"" + selected.getMovieTitle() + "\"?")
                    .setPositiveButton("Так", (dialog, which) -> {
                        try {
                            db.ticketDao().delete(selected);
                            loadTickets();
                            Toast.makeText(this, "Квиток видалено", Toast.LENGTH_SHORT).show();
                        } catch (Exception e) {
                            Toast.makeText(this, "Помилка в опрацюванні запиту", Toast.LENGTH_SHORT).show();
                        }
                    })
                    .setNegativeButton("Скасувати", null)
                    .show();
            return true;
        });
    }
    @Override
    protected void onResume() {
        super.onResume();
        loadTickets();
    }
    private void loadTickets() {
        try {
            tickets = db.ticketDao().getAll();
            String[] items = new String[tickets.size()];
            for (int i = 0; i < tickets.size(); i++) {
                Ticket t = tickets.get(i);
                items[i] = t.getMovieTitle() + " | ряд: " + t.getRowNumber() + " | місце: " + t.getSeatNumber();
            }
            adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, items);
            listView.setAdapter(adapter);
        } catch (Exception e) {
            Toast.makeText(this, "Помилка в опрацюванні запиту", Toast.LENGTH_SHORT).show();
        }
    }
}