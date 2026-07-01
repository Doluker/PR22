package com.example.pr22;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.HashMap;

public class MainActivity extends AppCompatActivity implements ContactAdapter.OnContactClickListener {
    private EditText etName, etPhone;
    private Button btnSave;
    private RecyclerView recyclerView;
    private DatabaseHelper dbHelper;
    private ContactAdapter adapter;
    private ArrayList<HashMap<String, String>> contactList;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        btnSave = findViewById(R.id.btnSave);
        recyclerView = findViewById(R.id.recyclerViewContacts);
        dbHelper = new DatabaseHelper(this);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        refreshContactsList();
        btnSave.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String phone = etPhone.getText().toString().trim();
                if (name.isEmpty() || phone.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Заполните имя и номер!", Toast.LENGTH_SHORT).show();
                    return;
                }
                boolean isSaved = dbHelper.addContact(name, phone);
                if (isSaved) {
                    Toast.makeText(MainActivity.this, "Контакт сохранен", Toast.LENGTH_SHORT).show();
                    etName.setText("");
                    etPhone.setText("");
                    refreshContactsList(); // Обновляем UI
                } else {
                    Toast.makeText(MainActivity.this, "Ошибка сохранения!", Toast.LENGTH_SHORT).show();
                }
            }
        });
    }
    private void refreshContactsList() {
        contactList = dbHelper.getAllContacts();
        adapter = new ContactAdapter(contactList, this);
        recyclerView.setAdapter(adapter);
    }
    @Override
    public void onContactClick(String phoneNumber) {
        Intent intent = new Intent(Intent.ACTION_DIAL);
        intent.setData(Uri.parse("tel:" + phoneNumber));
        startActivity(intent);
    }
}