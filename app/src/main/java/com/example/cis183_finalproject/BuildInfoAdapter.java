package com.example.cis183_finalproject;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import java.util.ArrayList;

public class BuildInfoAdapter extends BaseAdapter {

    Context context;
    ArrayList<Build> builds;
    DatabaseHelper db;

    public BuildInfoAdapter(Context c, ArrayList<Build> b, DatabaseHelper dbhelper)
    {
        context = c;
        builds = b;
        db = dbhelper;
    }

    @Override
    public int getCount()
    {
        return builds.size();
    }

    @Override
    public Object getItem(int position)
    {
        return builds.get(position);
    }

    @Override
    public long getItemId(int position)
    {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent)
    {
        if(convertView == null)
        {
            LayoutInflater inflater = (LayoutInflater) context.getSystemService(Context.LAYOUT_INFLATER_SERVICE);
            convertView = inflater.inflate(R.layout.build_info_cell, parent, false);
        }

        Build b = builds.get(position);

        TextView tvUsername        = convertView.findViewById(R.id.tv_v_buildCell_username);
        TextView tvBuildName       = convertView.findViewById(R.id.tv_v_buildCell_buildName);

        TextView tvWeapon1         = convertView.findViewById(R.id.tv_v_buildCell_weaponOne);
        TextView tvStatsWeapon1    = convertView.findViewById(R.id.tv_v_buildCell_statsWeaponOne);

        TextView tvWeapon2         = convertView.findViewById(R.id.tv_v_buildCell_weaponTwo);
        TextView tvStatsWeapon2    = convertView.findViewById(R.id.tv_v_buildCell_statsWeaponTwo);

        TextView tvSpell1          = convertView.findViewById(R.id.tv_v_buildCell_spellOne);
        TextView tvStatsSpell1     = convertView.findViewById(R.id.tv_v_buildCell_statsSpellOne);

        TextView tvSpell2          = convertView.findViewById(R.id.tv_v_buildCell_spellTwo);
        TextView tvStatsSpell2     = convertView.findViewById(R.id.tv_v_buildCell_statsSpellTwo);

        TextView tvHelmet          = convertView.findViewById(R.id.tv_v_buildCell_helmet);
        TextView tvChest           = convertView.findViewById(R.id.tv_v_buildCell_chest);
        TextView tvPants           = convertView.findViewById(R.id.tv_v_buildCell_pants);
        TextView tvArmorStats      = convertView.findViewById(R.id.tv_v_buildCell_statsArmor);

        // Lookup weapons
        Weapon w1 = db.getWeaponById(b.weaponId1);
        Weapon w2 = db.getWeaponById(b.weaponId2);

        // Lookup spells
        Spell s1 = db.getSpellById(b.spellId1);
        Spell s2 = db.getSpellById(b.spellId2);

        // Lookup armor
        Armor helmet = db.getArmorById(b.helmetId);
        Armor chest  = db.getArmorById(b.chestId);
        Armor pants  = db.getArmorById(b.pantsId);


        tvUsername.setText("User: " + b.bUsername);
        tvBuildName.setText("Build: " + b.name);

        // Set TextViews with actual stats
        tvWeapon1.setText("Weapon 1: " + w1.name);
        tvStatsWeapon1.setText("Damage: " + w1.damage + " (" + w1.damageType + "), Weight: " + w1.weight);

        tvWeapon2.setText("Weapon 2: " + w2.name);
        tvStatsWeapon2.setText("Damage: " + w2.damage + " (" + w2.damageType + "), Weight: " + w2.weight);

        tvSpell1.setText("Spell 1: " + s1.name);
        tvStatsSpell1.setText("Damage: " + s1.damage + " (" + s1.damageType + "), Cost: " + s1.cost);

        tvSpell2.setText("Spell 2: " + s2.name);
        tvStatsSpell2.setText("Damage: " + s2.damage + " (" + s2.damageType + "), Cost: " + s2.cost);

// Armor stats
        int totalProtection = helmet.protection + chest.protection + pants.protection;
        int totalWeight     = helmet.weight + chest.weight + pants.weight;
        tvHelmet.setText("Helmet: " + helmet.name);
        tvChest.setText("Chest: " + chest.name);
        tvPants.setText("Pants: " + pants.name);
        tvArmorStats.setText("Total Protection: " + totalProtection + ", Total Weight: " + totalWeight);

        return convertView;



    }




}
