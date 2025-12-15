package com.example.cis183_finalproject;

import android.content.Intent;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    DatabaseHelper dbHelper;
    SQLiteDatabase db;
    Button btn_j_test;
    EditText et_j_username;
    EditText et_j_password;
    Button btn_j_login;
    Button btn_j_register;
    TextView tv_j_error_notFound;
    TextView tv_j_error_incorrect;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        dbHelper = new DatabaseHelper(this);
        dbHelper.initAllTables();
        db = dbHelper.getReadableDatabase();
        btn_j_test = findViewById(R.id.btn_v_main_test);
        et_j_username = findViewById(R.id.et_v_login_username);
        et_j_password = findViewById(R.id.et_v_login_password);
        btn_j_login = findViewById(R.id.btn_v_login_login);
        btn_j_register = findViewById(R.id.btn_v_login_register);
        tv_j_error_notFound = findViewById(R.id.tv_v_login_error_notFound);
        tv_j_error_incorrect = findViewById(R.id.tv_v_login_error_incorrect);

        //making error messages invisible by default
        tv_j_error_incorrect.setVisibility(View.INVISIBLE);
        tv_j_error_notFound.setVisibility(View.INVISIBLE);


//        btn_j_test.setOnClickListener(v -> {
//
//            // --- USERS ---
//            Cursor cu = db.rawQuery("SELECT * FROM Users", null);
//            Log.d("DB_USERS", "*** USERS TABLE ***");
//            if (cu.getCount() == 0) Log.d("DB_USERS", "Empty.");
//            while (cu.moveToNext()) {
//                Log.d("DB_USERS",
//                        "username: " + cu.getString(cu.getColumnIndexOrThrow("username")) +
//                                ", fname: " + cu.getString(cu.getColumnIndexOrThrow("fname")) +
//                                ", lname: " + cu.getString(cu.getColumnIndexOrThrow("lname")) +
//                                ", email: " + cu.getString(cu.getColumnIndexOrThrow("email")) +
//                                ", password: " + cu.getString(cu.getColumnIndexOrThrow("password")));
//            }
//            cu.close();
//
//            // --- WEAPONS ---
//            Cursor cw = db.rawQuery("SELECT * FROM Weapons", null);
//            Log.d("DB_WEAPONS", "*** WEAPONS TABLE ***");
//            if (cw.getCount() == 0) Log.d("DB_WEAPONS", "Empty.");
//            while (cw.moveToNext()) {
//                Log.d("DB_WEAPONS",
//                        "weaponId: " + cw.getInt(cw.getColumnIndexOrThrow("weaponId")) +
//                                ", name: " + cw.getString(cw.getColumnIndexOrThrow("name")) +
//                                ", type: " + cw.getString(cw.getColumnIndexOrThrow("type")) +
//                                ", damage: " + cw.getInt(cw.getColumnIndexOrThrow("damage")) +
//                                ", damageType: " + cw.getString(cw.getColumnIndexOrThrow("damageType")) +
//                                ", weight: " + cw.getInt(cw.getColumnIndexOrThrow("weight")));
//            }
//            cw.close();
//
//            // --- SPELLS ---
//            Cursor cs = db.rawQuery("SELECT * FROM Spells", null);
//            Log.d("DB_SPELLS", "*** SPELLS TABLE ***");
//            if (cs.getCount() == 0) Log.d("DB_SPELLS", "Empty.");
//            while (cs.moveToNext()) {
//                Log.d("DB_SPELLS",
//                        "spellId: " + cs.getInt(cs.getColumnIndexOrThrow("spellId")) +
//                                ", name: " + cs.getString(cs.getColumnIndexOrThrow("name")) +
//                                ", type: " + cs.getString(cs.getColumnIndexOrThrow("type")) +
//                                ", damage: " + cs.getInt(cs.getColumnIndexOrThrow("damage")) +
//                                ", damageType: " + cs.getString(cs.getColumnIndexOrThrow("damageType")) +
//                                ", cost: " + cs.getInt(cs.getColumnIndexOrThrow("cost")));
//            }
//            cs.close();
//
//            // --- ARMORS ---
//            Cursor ca = db.rawQuery("SELECT * FROM Armors", null);
//            Log.d("DB_ARMORS", "*** ARMORS TABLE ***");
//            if (ca.getCount() == 0) Log.d("DB_ARMORS", "Empty.");
//            while (ca.moveToNext()) {
//                Log.d("DB_ARMORS",
//                        "armorId: " + ca.getInt(ca.getColumnIndexOrThrow("armorId")) +
//                                ", name: " + ca.getString(ca.getColumnIndexOrThrow("name")) +
//                                ", type: " + ca.getString(ca.getColumnIndexOrThrow("type")) +
//                                ", weight: " + ca.getInt(ca.getColumnIndexOrThrow("weight")) +
//                                ", protection: " + ca.getInt(ca.getColumnIndexOrThrow("protection")));
//            }
//            ca.close();
//
//            // --- BUILDS (raw IDs) ---
//            Cursor cb = db.rawQuery("SELECT * FROM Builds", null);
//            Log.d("DB_BUILDS", "*** BUILDS TABLE (RAW IDs) ***");
//            if (cb.getCount() == 0) Log.d("DB_BUILDS", "Empty.");
//            while (cb.moveToNext()) {
//                Log.d("DB_BUILDS",
//                        "buildId: " + cb.getInt(cb.getColumnIndexOrThrow("buildId")) +
//                                ", name: " + cb.getString(cb.getColumnIndexOrThrow("name")) +
//                                ", user: " + cb.getString(cb.getColumnIndexOrThrow("bUsername")) +
//                                ", weaponId1: " + cb.getInt(cb.getColumnIndexOrThrow("weaponId1")) +
//                                ", weaponId2: " + cb.getInt(cb.getColumnIndexOrThrow("weaponId2")) +
//                                ", spellId1: " + cb.getInt(cb.getColumnIndexOrThrow("spellId1")) +
//                                ", spellId2: " + cb.getInt(cb.getColumnIndexOrThrow("spellId2")) +
//                                ", helmetId: " + cb.getInt(cb.getColumnIndexOrThrow("helmetId")) +
//                                ", chestId: " + cb.getInt(cb.getColumnIndexOrThrow("chestId")) +
//                                ", pantsId: " + cb.getInt(cb.getColumnIndexOrThrow("pantsId")));
//            }
//            cb.close();
//
//        });

        btn_j_register.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainActivity.this, RegisterPage.class));
            }
        });

        btn_j_login.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                String username = et_j_username.getText().toString();
                String password = et_j_password.getText().toString();

                if (!username.isEmpty() || !password.isEmpty())
                {
                    Cursor cursor = db.rawQuery("SELECT password FROM Users WHERE username = ?", new String[]{username});

                    if (cursor.getCount() == 0)
                    {
                        /// ERROR, username was not found
                        tv_j_error_notFound.setVisibility(View.VISIBLE);
                        cursor.close();
                    }
                    else
                    {
                        /// the query grabbed something so see what it is
                        cursor.moveToFirst();
                        String passwordInDB = cursor.getString(cursor.getColumnIndexOrThrow("password"));
                        cursor.close();

                        if(passwordInDB.equals(password))
                        {
                            ///passwords match
                            tv_j_error_notFound.setVisibility(View.INVISIBLE);
                            tv_j_error_incorrect.setVisibility(View.INVISIBLE);

                            Log.d("LOGIN ", "Login successful for user: " + username);

                            DatabaseHelper.setLoggedUser(et_j_username.getText().toString());
                            //add next activity here
                            startActivity(new Intent(MainActivity.this, BuildOptionsPage.class));
                        }
                        else
                        {
                            /// passwords no match
                            tv_j_error_incorrect.setVisibility(View.VISIBLE);

                        }


                    }



                }



            }
        });

    }



}