package com.example.cis183_finalproject;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class NewBuildPage extends AppCompatActivity {

    EditText et_j_buildName;
    Spinner sp_j_weaponOne;
    TextView tv_j_statsWeaponOne;
    Spinner sp_j_weaponTwo;
    TextView tv_j_statsWeaponTwo;
    Spinner sp_j_spellOne;
    TextView tv_j_statsSpellOne;
    Spinner sp_j_spellTwo;
    TextView tv_j_statsSpellTwo;
    Spinner sp_j_helmet;
    TextView tv_j_statsHelmet;
    Spinner sp_j_chest;
    TextView tv_j_statsChest;
    Spinner sp_j_pants;
    TextView tv_j_statsPants;
    Button btn_j_back;
    Button btn_j_create;
    Button btn_j_update;
    DatabaseHelper db;
    int buildId;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_new_build_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        et_j_buildName = findViewById(R.id.et_v_newBuild_buildName);
        sp_j_weaponOne = findViewById(R.id.sp_v_newBuild_weaponOne);
        tv_j_statsWeaponOne = findViewById(R.id.tv_v_newBuild_statsWeaponOne);
        sp_j_weaponTwo = findViewById(R.id.sp_v_newBuild_weaponTwo);
        tv_j_statsWeaponTwo = findViewById(R.id.tv_v_newBuild_statsWeaponTwo);
        sp_j_spellOne = findViewById(R.id.sp_v_newBuild_spellOne);
        tv_j_statsSpellOne = findViewById(R.id.tv_v_newBuild_statsSpellOne);
        sp_j_spellTwo = findViewById(R.id.sp_v_newBuild_spellTwo);
        tv_j_statsSpellTwo = findViewById(R.id.tv_v_newBuild_statsSpellTwo);
        sp_j_helmet = findViewById(R.id.sp_v_newBuild_helmet);
        tv_j_statsHelmet = findViewById(R.id.tv_v_newBuild_statsHelmet);
        sp_j_chest = findViewById(R.id.sp_v_newBuild_chest);
        tv_j_statsChest = findViewById(R.id.tv_v_newBuild_statsChest);
        sp_j_pants = findViewById(R.id.sp_v_newBuild_pants);
        tv_j_statsPants = findViewById(R.id.tv_v_newBuild_statsPants);
        btn_j_back = findViewById(R.id.btn_v_newBuild_back);
        btn_j_create = findViewById(R.id.btn_v_newBuild_create);
        btn_j_update = findViewById(R.id.btn_v_newBuild_Update);

        db = new DatabaseHelper(this);

        //pull buildId out of extra
        Intent intent = getIntent();
        buildId = intent.getIntExtra("buildId", -1);

        fillSpinners();
        if(buildId != -1)
        {
            loadBuildData(buildId);
        }

        btn_j_update.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                String buildName = et_j_buildName.getText().toString().trim();
                if (!buildName.isEmpty())
                {
                    if(sp_j_weaponOne.getSelectedItem() != null && sp_j_weaponTwo.getSelectedItem() != null && sp_j_spellOne.getSelectedItem() != null && sp_j_spellTwo.getSelectedItem() != null && sp_j_helmet.getSelectedItem() != null && sp_j_chest.getSelectedItem() != null && sp_j_pants.getSelectedItem() != null)
                    {
                        // Get selected items from spinners
                        Weapon selectedWeapon1 = (Weapon) sp_j_weaponOne.getSelectedItem();
                        Weapon selectedWeapon2 = (Weapon) sp_j_weaponTwo.getSelectedItem();

                        Spell selectedSpell1 = (Spell) sp_j_spellOne.getSelectedItem();
                        Spell selectedSpell2 = (Spell) sp_j_spellTwo.getSelectedItem();

                        Armor selectedHelmet = (Armor) sp_j_helmet.getSelectedItem();
                        Armor selectedChest  = (Armor) sp_j_chest.getSelectedItem();
                        Armor selectedPants  = (Armor) sp_j_pants.getSelectedItem();

                        // Build object to insert
                        Build updatedBuild = new Build(
                                buildId,
                                buildName,
                                DatabaseHelper.loggedUsername,
                                selectedWeapon1.weaponId,
                                selectedWeapon2.weaponId,
                                selectedSpell1.spellId,
                                selectedSpell2.spellId,
                                selectedHelmet.armorId,
                                selectedChest.armorId,
                                selectedPants.armorId
                        );

                        db.updateBuild(updatedBuild);


                        startActivity(new Intent(NewBuildPage.this, BuildOptionsPage.class));
                    }


                }
            }
        });

        btn_j_create.setOnClickListener(v -> {

            String buildName = et_j_buildName.getText().toString().trim();
            if (!buildName.isEmpty())
            {
                if(sp_j_weaponOne.getSelectedItem() != null && sp_j_weaponTwo.getSelectedItem() != null && sp_j_spellOne.getSelectedItem() != null && sp_j_spellTwo.getSelectedItem() != null && sp_j_helmet.getSelectedItem() != null && sp_j_chest.getSelectedItem() != null && sp_j_pants.getSelectedItem() != null)
                {
                    // Get selected items from spinners
                    Weapon selectedWeapon1 = (Weapon) sp_j_weaponOne.getSelectedItem();
                    Weapon selectedWeapon2 = (Weapon) sp_j_weaponTwo.getSelectedItem();

                    Spell selectedSpell1 = (Spell) sp_j_spellOne.getSelectedItem();
                    Spell selectedSpell2 = (Spell) sp_j_spellTwo.getSelectedItem();

                    Armor selectedHelmet = (Armor) sp_j_helmet.getSelectedItem();
                    Armor selectedChest  = (Armor) sp_j_chest.getSelectedItem();
                    Armor selectedPants  = (Armor) sp_j_pants.getSelectedItem();

                    // Build object to insert
                    Build newBuild = new Build(
                            0, // buildId will be auto-assigned
                            buildName,
                            DatabaseHelper.loggedUsername,
                            selectedWeapon1.weaponId,
                            selectedWeapon2.weaponId,
                            selectedSpell1.spellId,
                            selectedSpell2.spellId,
                            selectedHelmet.armorId,
                            selectedChest.armorId,
                            selectedPants.armorId
                    );

                    db.insertBuild(newBuild);


                    startActivity(new Intent(NewBuildPage.this, BuildOptionsPage.class));
                }


            }


        });

        btn_j_back.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(NewBuildPage.this, BuildOptionsPage.class));
            }
        });

        sp_j_weaponOne.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Weapon selected = (Weapon) parent.getItemAtPosition(position);
                tv_j_statsWeaponOne.setText("Damage: " + selected.damage + " (" + selected.damageType + "), Weight: " + selected.weight);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                tv_j_statsWeaponOne.setText("");
            }
        });

        // Weapon Two
        sp_j_weaponTwo.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Weapon selected = (Weapon) parent.getItemAtPosition(position);
                tv_j_statsWeaponTwo.setText("Damage: " + selected.damage + " (" + selected.damageType + "), Weight: " + selected.weight);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { tv_j_statsWeaponTwo.setText(""); }
        });

// Spell One
        sp_j_spellOne.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Spell selected = (Spell) parent.getItemAtPosition(position);
                tv_j_statsSpellOne.setText("Damage: " + selected.damage + " (" + selected.damageType + "), Cost: " + selected.cost);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { tv_j_statsSpellOne.setText(""); }
        });

// Spell Two
        sp_j_spellTwo.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Spell selected = (Spell) parent.getItemAtPosition(position);
                tv_j_statsSpellTwo.setText("Damage: " + selected.damage + " (" + selected.damageType + "), Cost: " + selected.cost);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { tv_j_statsSpellTwo.setText(""); }
        });

// Helmet
        sp_j_helmet.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Armor selected = (Armor) parent.getItemAtPosition(position);
                tv_j_statsHelmet.setText("Protection: " + selected.protection + ", Weight: " + selected.weight);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { tv_j_statsHelmet.setText(""); }
        });

// Chest
        sp_j_chest.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Armor selected = (Armor) parent.getItemAtPosition(position);
                tv_j_statsChest.setText("Protection: " + selected.protection + ", Weight: " + selected.weight);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { tv_j_statsChest.setText(""); }
        });

// Pants
        sp_j_pants.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                Armor selected = (Armor) parent.getItemAtPosition(position);
                tv_j_statsPants.setText("Protection: " + selected.protection + ", Weight: " + selected.weight);
            }
            @Override
            public void onNothingSelected(AdapterView<?> parent) { tv_j_statsPants.setText(""); }
        });




    }

    private void loadBuildData(int buildId) {
        Build b = db.getBuildById(buildId);

        // Set build name
        et_j_buildName.setText(b.name);

        // -----------------------------
        // Weapons
        // -----------------------------
        ArrayList<Weapon> weapons = db.getAllWeapons();
        ArrayAdapter<Weapon> weaponAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, weapons);
        weaponAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        sp_j_weaponOne.setAdapter(weaponAdapter);
        sp_j_weaponOne.setSelection(getWeaponIndexById(weapons, b.weaponId1));

        sp_j_weaponTwo.setAdapter(weaponAdapter);
        sp_j_weaponTwo.setSelection(getWeaponIndexById(weapons, b.weaponId2));

        Weapon w1 = db.getWeaponById(b.weaponId1);
        Weapon w2 = db.getWeaponById(b.weaponId2);
        tv_j_statsWeaponOne.setText("Damage: " + w1.damage + " (" + w1.damageType + "), Weight: " + w1.weight);
        tv_j_statsWeaponTwo.setText("Damage: " + w2.damage + " (" + w2.damageType + "), Weight: " + w2.weight);

        // -----------------------------
        // Spells
        // -----------------------------
        ArrayList<Spell> spells = db.getAllSpells();
        ArrayAdapter<Spell> spellAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, spells);
        spellAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        sp_j_spellOne.setAdapter(spellAdapter);
        sp_j_spellOne.setSelection(getSpellIndexById(spells, b.spellId1));

        sp_j_spellTwo.setAdapter(spellAdapter);
        sp_j_spellTwo.setSelection(getSpellIndexById(spells, b.spellId2));

        Spell s1 = db.getSpellById(b.spellId1);
        Spell s2 = db.getSpellById(b.spellId2);
        tv_j_statsSpellOne.setText("Damage: " + s1.damage + " (" + s1.damageType + "), Cost: " + s1.cost);
        tv_j_statsSpellTwo.setText("Damage: " + s2.damage + " (" + s2.damageType + "), Cost: " + s2.cost);

        // -----------------------------
        // Armor
        // -----------------------------
        ArrayList<Armor> armors = db.getAllArmors();
        ArrayAdapter<Armor> armorAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, armors);
        armorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);

        sp_j_helmet.setAdapter(armorAdapter);
        sp_j_helmet.setSelection(getArmorIndexById(armors, b.helmetId));

        sp_j_chest.setAdapter(armorAdapter);
        sp_j_chest.setSelection(getArmorIndexById(armors, b.chestId));

        sp_j_pants.setAdapter(armorAdapter);
        sp_j_pants.setSelection(getArmorIndexById(armors, b.pantsId));

        Armor helmet = db.getArmorById(b.helmetId);
        Armor chest = db.getArmorById(b.chestId);
        Armor pants = db.getArmorById(b.pantsId);

        tv_j_statsHelmet.setText("Protection: " + helmet.protection + ", Weight: " + helmet.weight);
        tv_j_statsChest.setText("Protection: " + chest.protection + ", Weight: " + chest.weight);
        tv_j_statsPants.setText("Protection: " + pants.protection + ", Weight: " + pants.weight);
    }

    private int getWeaponIndexById(ArrayList<Weapon> weapons, int id)
    {
        for (int i = 0; i < weapons.size(); i++)
        {
            if (weapons.get(i).weaponId == id)
            {
                return i;
            }
        }
        return 0;
    }

    private int getSpellIndexById(ArrayList<Spell> spells, int id)
    {
        for (int i = 0; i < spells.size(); i++)
        {
            if (spells.get(i).spellId == id)
            {
                return i;
            }
        }
        return 0;
    }

    private int getArmorIndexById(ArrayList<Armor> armors, int id)
    {
        for (int i = 0; i < armors.size(); i++)
        {
            if (armors.get(i).armorId == id)
            {
                return i;
            }
        }
        return 0;
    }

    private void fillSpinners()
    {
        // Weapons
        ArrayList<Weapon> weapons = db.getAllWeapons();
        ArrayAdapter<Weapon> weaponAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, weapons);
        weaponAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp_j_weaponOne.setAdapter(weaponAdapter);
        sp_j_weaponTwo.setAdapter(weaponAdapter);

        // Spells
        ArrayList<Spell> spells = db.getAllSpells();
        ArrayAdapter<Spell> spellAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, spells);
        spellAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp_j_spellOne.setAdapter(spellAdapter);
        sp_j_spellTwo.setAdapter(spellAdapter);

        // Armors
        ArrayList<Armor> armors = db.getAllArmors();
        ArrayAdapter<Armor> armorAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, armors);
        armorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        sp_j_helmet.setAdapter(armorAdapter);
        sp_j_chest.setAdapter(armorAdapter);
        sp_j_pants.setAdapter(armorAdapter);
    }


}
