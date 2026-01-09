package com.example.fragmentexample;

import android.app.DatePickerDialog;
import android.app.TimePickerDialog;
import android.os.Bundle;
import android.view.ContextMenu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.PopupMenu;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

import java.util.Calendar;

public class MenuDemoActivity extends AppCompatActivity {

    private TextView contextTarget;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_demo);

        Button btnAlert = findViewById(R.id.btn_alert);
        Button btnCustom = findViewById(R.id.btn_custom);
        Button btnDate = findViewById(R.id.btn_date);
        Button btnTime = findViewById(R.id.btn_time);
        Button btnFragment = findViewById(R.id.btn_fragment);
        Button btnPopup = findViewById(R.id.btn_popup);

        contextTarget = findViewById(R.id.context_target);

        // Register TextView for Context Menu (long press)
        registerForContextMenu(contextTarget);

        btnAlert.setOnClickListener(v -> showAlertDialog());
        btnCustom.setOnClickListener(v -> showCustomDialog());
        btnDate.setOnClickListener(v -> showDatePicker());
        btnTime.setOnClickListener(v -> showTimePicker());
        btnFragment.setOnClickListener(v -> showDialogFragment());
        btnPopup.setOnClickListener(this::showPopupMenu);
    }

    /* ---------------- Context Menu ---------------- */

    @Override
    public void onCreateContextMenu(ContextMenu menu, View v, ContextMenu.ContextMenuInfo menuInfo) {
        super.onCreateContextMenu(menu, v, menuInfo);
        getMenuInflater().inflate(R.menu.context_menu, menu);
    }

    @Override
    public boolean onContextItemSelected(MenuItem item) {
        Toast.makeText(this, item.getTitle() + " selected", Toast.LENGTH_SHORT).show();
        return true;
    }

    /* ---------------- Popup Menu ---------------- */

    private void showPopupMenu(View anchor) {
        PopupMenu popupMenu = new PopupMenu(this, anchor);
        popupMenu.getMenuInflater().inflate(R.menu.popup_menu, popupMenu.getMenu());

        popupMenu.setOnMenuItemClickListener(item -> {
            Toast.makeText(this, item.getTitle() + " clicked", Toast.LENGTH_SHORT).show();
            return true;
        });

        popupMenu.show();
    }

    /* ---------------- Dialogs ---------------- */

    // 1. AlertDialog
    private void showAlertDialog() {
        new AlertDialog.Builder(this)
                .setTitle("AlertDialog")
                .setMessage("This is a standard AlertDialog example.")
                .setPositiveButton("OK", null)
                .setNegativeButton("Cancel", null)
                .show();
    }

    // 2. Custom Dialog
    private void showCustomDialog() {
        View view = getLayoutInflater().inflate(R.layout.dialog_custom, null);

        new AlertDialog.Builder(this)
                .setTitle("Custom Dialog")
                .setView(view)
                .setPositiveButton("Close", null)
                .show();
    }

    // 3. DatePickerDialog
    private void showDatePicker() {
        Calendar calendar = Calendar.getInstance();

        new DatePickerDialog(
                this,
                (view, year, month, dayOfMonth) ->
                        Toast.makeText(
                                this,
                                dayOfMonth + "/" + (month + 1) + "/" + year,
                                Toast.LENGTH_SHORT
                        ).show(),
                calendar.get(Calendar.YEAR),
                calendar.get(Calendar.MONTH),
                calendar.get(Calendar.DAY_OF_MONTH)
        ).show();
    }

    // 4. TimePickerDialog
    private void showTimePicker() {
        Calendar calendar = Calendar.getInstance();

        new TimePickerDialog(
                this,
                (view, hourOfDay, minute) ->
                        Toast.makeText(
                                this,
                                hourOfDay + ":" + minute,
                                Toast.LENGTH_SHORT
                        ).show(),
                calendar.get(Calendar.HOUR_OF_DAY),
                calendar.get(Calendar.MINUTE),
                true
        ).show();
    }

    // 5. DialogFragment (Recommended)
    private void showDialogFragment() {
        new ExampleDialogFragment()
                .show(getSupportFragmentManager(), "ExampleDialog");
    }
}
