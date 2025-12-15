package com.example.cis183_finalproject;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterPage extends AppCompatActivity {

    EditText et_j_username;
    EditText et_j_fname;
    EditText et_j_lname;
    EditText et_j_email;
    EditText et_j_password;
    Button btn_j_register;
    Button btn_j_back;
    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        et_j_username = findViewById(R.id.et_v_register_username);
        et_j_fname = findViewById(R.id.et_v_register_fname);
        et_j_lname = findViewById(R.id.et_v_register_lname);
        et_j_email = findViewById(R.id.et_v_register_email);
        et_j_password = findViewById(R.id.et_v_register_password);
        btn_j_register = findViewById(R.id.btn_v_register_register);
        btn_j_back = findViewById(R.id.btn_v_register_back);

        db = new DatabaseHelper(this);


        btn_j_register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                //check if username exists
                //add User to database
                //go to login screen
                String username = et_j_username.getText().toString().trim();
                String fname = et_j_fname.getText().toString().trim();
                String lname = et_j_lname.getText().toString().trim();
                String email = et_j_email.getText().toString().trim();
                String password = et_j_password.getText().toString().trim();

                //check if filled
                if(!username.isEmpty() && !fname.isEmpty() && !lname.isEmpty() && !email.isEmpty() && !password.isEmpty())
                {
                    Cursor cursor = db.getUserByUsername(username);
                    if(!cursor.moveToFirst())
                    {
                        //if cannot move to first then there is no username that exists already that matches the inputted one
                        cursor.close();


                        db.addUser(username, fname, lname, email, password);
                        startActivity(new Intent(RegisterPage.this, MainActivity.class));

                    }
                }

            }
        });

        btn_j_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(RegisterPage.this, MainActivity.class));
            }
        });


    }
}