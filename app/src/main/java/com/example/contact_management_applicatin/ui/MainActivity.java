package com.example.contact_management_applicatin.ui;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.contact_management_applicatin.R;
import com.example.contact_management_applicatin.adapter.ContactAdapter;
import com.example.contact_management_applicatin.data.Contact;
import com.example.contact_management_applicatin.data.ContactDatabase;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private EditText etName, etPhone;
    private Button btnAdd;
    private RecyclerView recyclerView;

    private ContactAdapter adapter;
    private ContactDatabase database;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etName = findViewById(R.id.etName);
        etPhone = findViewById(R.id.etPhone);
        btnAdd = findViewById(R.id.btnAdd);
        recyclerView = findViewById(R.id.recyclerView);

        database = ContactDatabase.getInstance(this);

        adapter = new ContactAdapter(new ArrayList<>());
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        loadContacts();

        btnAdd.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String name = etName.getText().toString().trim();
                String phone = etPhone.getText().toString().trim();

                if (!name.isEmpty() && !phone.isEmpty()) {
                    database.contactDao().insert(new Contact(name, phone));
                    etName.setText("");
                    etPhone.setText("");
                    loadContacts();
                }
            }
        });
    }

    private void loadContacts() {
        List<Contact> contacts = database.contactDao().getAllContacts();
        adapter.setContacts(contacts);
    }
}
