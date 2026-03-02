package com.example.contact_management_applicatin.ui;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.example.contact_management_applicatin.R;

public class ContactDetailActivity extends AppCompatActivity {

    TextView tvDetailName, tvDetailPhone;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_contact_detail);

        tvDetailName = findViewById(R.id.tvDetailName);
        tvDetailPhone = findViewById(R.id.tvDetailPhone);

        // Get data from intent
        String name = getIntent().getStringExtra("name");
        String phone = getIntent().getStringExtra("phone");

        tvDetailName.setText(name);
        tvDetailPhone.setText(phone);
    }
}
