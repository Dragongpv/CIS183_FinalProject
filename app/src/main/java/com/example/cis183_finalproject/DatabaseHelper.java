package com.example.cis183_finalproject;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper
{
    private static final String database_name = "UserBuilds.db";
    private static final String users_table_name = "Users";
    private static final String builds_table_name = "Builds";
    private static final String weapons_table_name = "Weapons";
    private static final String spells_table_name = "Spells";
    private static final String armors_table_name = "Armors";
    static String loggedUsername;

    public static void setLoggedUser(String loggedUsername) {
        DatabaseHelper.loggedUsername = loggedUsername;
    }

    public String getLoggedUser()
    {
        return loggedUsername;
    }

    public void addUser(String un, String fn, String ln, String em, String pw)
    {
        //get writeable version of the database
        SQLiteDatabase db = this.getWritableDatabase();

        db.execSQL("INSERT INTO " + users_table_name + " (username, fname, lname, email, password) VALUES (" + "'" + un + "', " + "'" + fn + "', " + "'" + ln + "', " + "'" + em + "', " + "'" + pw + "');");

        db.close();
    }




    public DatabaseHelper(Context c)
    {
        super(c, database_name, null, 5);
    }

    @Override
    public void onCreate(SQLiteDatabase db)
    {
        //creating users table
        db.execSQL("CREATE TABLE " + users_table_name + " (username varchar(50) primary key not null, fname varchar(50), lname varchar(50), email varchar(100), password varchar(50));");
        //creating builds table
        db.execSQL("CREATE TABLE " + builds_table_name + " (buildId integer primary key autoincrement not null, name varchar(50), bUsername varchar(50), weaponId1 integer, weaponId2 integer, spellId1 integer, spellId2 integer, helmetId integer, chestId integer, pantsId integer, FOREIGN KEY (bUsername) REFERENCES Users(username), FOREIGN KEY (weaponId1) REFERENCES Weapons(weaponId), FOREIGN KEY (weaponId2) REFERENCES Weapons(weaponId), FOREIGN KEY (spellId1) REFERENCES Spells(spellId), FOREIGN KEY (spellId2) REFERENCES Spells(spellId), FOREIGN KEY (helmetId) REFERENCES Armors(armorId), FOREIGN KEY (chestId) REFERENCES Armors(armorId), FOREIGN KEY (pantsId) REFERENCES Armors(armorId));");
        //creating weapons table
        db.execSQL("CREATE TABLE " + weapons_table_name + " (weaponId integer primary key autoincrement not null, name varchar(50), type varchar(50), damage integer, damageType varchar(50), weight integer);");
        //creating spells table
        db.execSQL("CREATE TABLE " + spells_table_name + " (spellId integer primary key autoincrement not null, name varchar(50), type varchar(50), damage integer, damageType varchar(50), cost integer);");
        //creating armor table
        db.execSQL("CREATE TABLE " + armors_table_name + " (armorId integer primary key autoincrement not null, name varchar(50), type varchar(50), weight integer, protection integer);");

    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {
        db.execSQL("DROP TABLE IF EXISTS " + users_table_name + ";");
        db.execSQL("DROP TABLE IF EXISTS " + builds_table_name + ";");
        db.execSQL("DROP TABLE IF EXISTS " + weapons_table_name + ";");
        db.execSQL("DROP TABLE IF EXISTS " + spells_table_name + ";");
        db.execSQL("DROP TABLE IF EXISTS " + armors_table_name + ";");

        //recreate the tables
        onCreate(db);
    }


    public void initAllTables()
    {
        initUsers();
        initWeapons();
        initArmors();
        initSpells();
        initBuilds();
    }

    private void initUsers()
    {
        //only add the data if there is nothing in the table
        if(countRecordsFromTable(users_table_name) == 0)
        {
            //get writeable version of the database
            SQLiteDatabase db = this.getWritableDatabase();

            //add dummy data
            //db.execSQL("CREATE TABLE " + users_table_name + " (username varchar(50) primary key not null, fname varchar(50), lname varchar(50), email varchar(100));");
            db.execSQL("INSERT INTO " + users_table_name + " (username, fname, lname, email, password) VALUES ('dragongpv', 'Granger', 'Vaughan', 'gray@gmail.com', 'rawr');");
            db.execSQL("INSERT INTO " + users_table_name + " (username, fname, lname, email, password) VALUES ('CheeseSucker', 'Caleb', 'Vaughan', 'cheese@gmail.com', 'cheese');");

        }
    }

    private void initWeapons()
    {
        //only add the data if tthere is nothing in the table
        if(countRecordsFromTable(weapons_table_name) == 0)
        {
            //get writeable version of the database
            SQLiteDatabase db = this.getWritableDatabase();

            //add dummy data
            // db.execSQL("CREATE TABLE " + weapons_table_name + " (weaponId integer primary key autoincrement not null, type varchar(50), damage integer, damageType varchar(50), weight integer);");
            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Iron Straight Sword', 'straight sword', 100, 'physical', 8);");
            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Knightfall Blade', 'straight sword', 120, 'physical', 9);");

            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Highland Greatsword', 'greatsword', 160, 'physical', 14);");
            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Dragonbone Greatsword', 'greatsword', 190, 'physical', 16);");

            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Silent Edge', 'dagger', 60, 'physical', 2);");
            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Assassin''s Needle', 'dagger', 75, 'physical', 3);");

            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Elderwood Staff', 'staff', 40, 'magic', 4);");
            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Staff of Winter Souls', 'staff', 90, 'magic', 5);");

            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Twin Serpent Blades', 'twinblade', 95, 'physical', 6);");
            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Dancing Crescent', 'twinblade', 110, 'magic', 7);");

            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Stonecrusher Hammer', 'warhammer', 180, 'physical', 16);");
            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Sunbreaker Maul', 'warhammer', 150, 'holy', 15);");

            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Radiant Longsword', 'holy sword', 120, 'holy', 10);");
            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Blade of Dawn', 'holy sword', 140, 'holy', 11);");

            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Onyx Katana', 'katana', 110, 'physical', 7);");
            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Moonveil Reaver', 'katana', 135, 'magic', 8);");

            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Crossbow of the Hunt', 'crossbow', 95, 'physical', 9);");
            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Stormbolt Crossbow', 'crossbow', 120, 'magic', 9);");

            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Guardian Shield', 'shield', 50, 'physical', 12);");
            db.execSQL("INSERT INTO " + weapons_table_name + " (name, type, damage, damageType, weight) VALUES ('Aegis of Light', 'shield', 75, 'holy', 14);");

        }
    }

    private void initSpells()
    {
        //only add the data if tthere is nothing in the table
        if(countRecordsFromTable(spells_table_name) == 0)
        {
            //get writeable version of the database
            SQLiteDatabase db = this.getWritableDatabase();

            //add dummy data
            //db.execSQL("CREATE TABLE " + spells_table_name + " (spellId integer primary key autoincrement not null, name varchar(50), type varchar(50), damage integer, damageType varchar(50), cost integer);");
            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Arcane Bolt', 'projectile', 80, 'magic', 15);");
            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Mystic Lance', 'projectile', 120, 'magic', 25);");

            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Flame Burst', 'aoe', 100, 'fire', 20);");
            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Inferno Wave', 'aoe', 160, 'fire', 35);");

            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Sunlight Spear', 'projectile', 150, 'holy', 30);");
            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Blessed Nova', 'aoe', 130, 'holy', 28);");

            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Shadow Orb', 'projectile', 90, 'dark', 18);");
            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Abyssal Surge', 'aoe', 150, 'dark', 33);");

            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Frost Shard', 'projectile', 70, 'magic', 12);");
            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Glacial Tempest', 'aoe', 140, 'magic', 30);");

            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Sacred Beam', 'projectile', 110, 'holy', 24);");
            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Holy Cascade', 'channeled', 180, 'holy', 40);");

            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Hellfire Comet', 'projectile', 200, 'fire', 45);");
            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Dark Spiral', 'channeled', 170, 'dark', 38);");
            db.execSQL("INSERT INTO " + spells_table_name + " (name, type, damage, damageType, cost) VALUES ('Rift Explosion', 'aoe', 190, 'dark', 42);");


        }
    }

    private void initArmors()
    {
        //only add the data if tthere is nothing in the table
        if(countRecordsFromTable(armors_table_name) == 0)
        {
            //get writeable version of the database
            SQLiteDatabase db = this.getWritableDatabase();

            //add dummy data
            //db.execSQL("CREATE TABLE " + armors_table_name + " (armorId integer primary key autoincrement not null, name varchar(50), type varchar(50), weight integer, protection integer);");

            //helmets
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Iron Soldier Helm', 'helmet', 5, 25);");
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Wanderer Hood', 'helmet', 2, 10);");
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Knight Commander Helm', 'helmet', 7, 32);");
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Enchanted Circlet', 'helmet', 1, 8);");
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Shadowsteel Mask', 'helmet', 3, 18);");

            //chests
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Iron Soldier Chestplate', 'chest', 12, 60);");
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Wanderer Coat', 'chest', 6, 28);");
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Knight Commander Armor', 'chest', 15, 72);");
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Enchanted Robe', 'chest', 4, 20);");
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Shadowsteel Jerkin', 'chest', 8, 40);");
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Guardian Battleplate', 'chest', 18, 80);");

            //pants
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Iron Soldier Greaves', 'pants', 7, 30);");
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Wanderer Trousers', 'pants', 3, 14);");
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Knight Commander Greaves', 'pants', 9, 38);");
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Enchanted Legwraps', 'pants', 2, 10);");
            db.execSQL("INSERT INTO " + armors_table_name + " (name, type, weight, protection) VALUES ('Shadowsteel Legguards', 'pants', 5, 22);");

        }
    }

    private void initBuilds()
    {
        //only add the data if tthere is nothing in the table
        if(countRecordsFromTable(builds_table_name) == 0)
        {
            //get writeable version of the database
            SQLiteDatabase db = this.getWritableDatabase();

            //add dummy data
            //db.execSQL("CREATE TABLE " + builds_table_name + " (buildId integer primary key autoincrement not null, name varchar(50), bUsername varchar(50), weaponId1 integer, weaponId2 integer, spellId1 integer, spellId2 integer, helmetId integer, chestId integer, pantsId integer, FOREIGN KEY (bUsername) REFERENCES Users(username), FOREIGN KEY (weaponId1) REFERENCES Weapons(weaponId), FOREIGN KEY (weaponId2) REFERENCES Weapons(weaponId), FOREIGN KEY (spellId1) REFERENCES Spells(spellId), FOREIGN KEY (spellId2) REFERENCES Spells(spellId), FOREIGN KEY (helmetId) REFERENCES Armors(armorId), FOREIGN KEY (chestId) REFERENCES Armors(armorId), FOREIGN KEY (pantsId) REFERENCES Armors(armorId));");
            db.execSQL("INSERT INTO " + builds_table_name + " (name, bUsername, weaponId1, weaponId2, spellId1, spellId2, helmetId, chestId, pantsId) VALUES ('Holy Knight', 'dragongpv', 1, 7, 5, 6, 1, 6, 12);");
            db.execSQL("INSERT INTO " + builds_table_name + " (name, bUsername, weaponId1, weaponId2, spellId1, spellId2, helmetId, chestId, pantsId) VALUES ('Shadow Duelist', 'dragongpv', 8, 3, 7, 8, 5, 10, 16);");
            db.execSQL("INSERT INTO " + builds_table_name + " (name, bUsername, weaponId1, weaponId2, spellId1, spellId2, helmetId, chestId, pantsId) VALUES ('Arcane Avenger', 'CheeseSucker', 2, 5, 3, 4, 2, 5, 9);");
        }
    }


    public int countRecordsFromTable(String tableName)
    {
        //get an instance of the a readable database
        //we only need readable because we are not adding anything to the database with this action
        SQLiteDatabase db = this.getReadableDatabase();

        //count the number of entries in the table that was passed to the function
        //this is a built-in function
        int numRows = (int) DatabaseUtils.queryNumEntries(db, tableName);

        //whenever you open the database you need to close it
        db.close();

        return numRows;
    }


    public Cursor getUserByUsername(String Username)
    {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.rawQuery("SELECT * FROM users WHERE username = ?", new String[]{Username});
    }


    public ArrayList<Build> getAllBuilds()
    {
        ArrayList<Build> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM Builds", null);

        while (cursor.moveToNext())
        {
            Build b = new Build(
                    cursor.getInt(cursor.getColumnIndexOrThrow("buildId")),
                    cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    cursor.getString(cursor.getColumnIndexOrThrow("bUsername")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("weaponId1")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("weaponId2")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("spellId1")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("spellId2")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("helmetId")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("chestId")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("pantsId"))
            );
            list.add(b);
        }

        cursor.close();
        db.close();
        return list;
    }

    public ArrayList<Build> getBuildsForUser(String username)
    {
        ArrayList<Build> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        Cursor cursor = db.rawQuery("SELECT * FROM Builds WHERE bUsername = ?", new String[]{username});

        if(cursor.moveToFirst())
        {
            do
            {
                Build b = new Build(
                        cursor.getInt(cursor.getColumnIndexOrThrow("buildId")),
                        cursor.getString(cursor.getColumnIndexOrThrow("name")),
                        cursor.getString(cursor.getColumnIndexOrThrow("bUsername")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("weaponId1")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("weaponId2")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("spellId1")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("spellId2")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("helmetId")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("chestId")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("pantsId"))
                );
                list.add(b);
            }
            while(cursor.moveToNext());

        }

        cursor.close();
        return list;
    }

    public Weapon getWeaponById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + weapons_table_name + " WHERE weaponId = ?", new String[]{String.valueOf(id)});

        Weapon w = null;
        if(cursor.moveToFirst()) {
            w = new Weapon(
                    cursor.getInt(cursor.getColumnIndexOrThrow("weaponId")),
                    cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    cursor.getString(cursor.getColumnIndexOrThrow("type")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("damage")),
                    cursor.getString(cursor.getColumnIndexOrThrow("damageType")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("weight"))
            );
        }
        cursor.close();
        return w;
    }

    public Spell getSpellById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + spells_table_name + " WHERE spellId = ?", new String[]{String.valueOf(id)});

        Spell s = null;
        if(cursor.moveToFirst()) {
            s = new Spell(
                    cursor.getInt(cursor.getColumnIndexOrThrow("spellId")),
                    cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    cursor.getString(cursor.getColumnIndexOrThrow("type")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("damage")),
                    cursor.getString(cursor.getColumnIndexOrThrow("damageType")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("cost"))
            );
        }
        cursor.close();
        return s;
    }

    public Armor getArmorById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + armors_table_name + " WHERE armorId = ?", new String[]{String.valueOf(id)});

        Armor a = null;
        if(cursor.moveToFirst()) {
            a = new Armor(
                    cursor.getInt(cursor.getColumnIndexOrThrow("armorId")),
                    cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    cursor.getString(cursor.getColumnIndexOrThrow("type")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("weight")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("protection"))
            );
        }
        cursor.close();
        return a;
    }

    public void deleteBuildById(int buildId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete("Builds", "buildId = ?", new String[]{String.valueOf(buildId)});
    }

    public ArrayList<Weapon> getAllWeapons()
    {
        ArrayList<Weapon> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + weapons_table_name, null);

        if (cursor.moveToFirst())
        {
            do
            {
                Weapon w = new Weapon(
                        cursor.getInt(cursor.getColumnIndexOrThrow("weaponId")),
                        cursor.getString(cursor.getColumnIndexOrThrow("name")),
                        cursor.getString(cursor.getColumnIndexOrThrow("type")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("damage")),
                        cursor.getString(cursor.getColumnIndexOrThrow("damageType")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("weight"))
                );
                list.add(w);
            }
            while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public ArrayList<Spell> getAllSpells()
    {
        ArrayList<Spell> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + spells_table_name, null);

        if (cursor.moveToFirst())
        {
            do
            {
                Spell s = new Spell(
                        cursor.getInt(cursor.getColumnIndexOrThrow("spellId")),
                        cursor.getString(cursor.getColumnIndexOrThrow("name")),
                        cursor.getString(cursor.getColumnIndexOrThrow("type")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("damage")),
                        cursor.getString(cursor.getColumnIndexOrThrow("damageType")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("cost"))
                );
                list.add(s);
            }
            while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public ArrayList<Armor> getAllArmors()
    {
        ArrayList<Armor> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + armors_table_name, null);

        if (cursor.moveToFirst())
        {
            do
            {
                Armor a = new Armor(
                        cursor.getInt(cursor.getColumnIndexOrThrow("armorId")),
                        cursor.getString(cursor.getColumnIndexOrThrow("name")),
                        cursor.getString(cursor.getColumnIndexOrThrow("type")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("weight")),
                        cursor.getInt(cursor.getColumnIndexOrThrow("protection"))
                );
                list.add(a);
            }
            while (cursor.moveToNext());
        }
        cursor.close();
        return list;
    }

    public Build getBuildById(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + builds_table_name + " WHERE buildId = ?", new String[]{String.valueOf(id)});

        Build b = null;
        if (cursor.moveToFirst()) {
            b = new Build(
                    cursor.getInt(cursor.getColumnIndexOrThrow("buildId")),
                    cursor.getString(cursor.getColumnIndexOrThrow("name")),
                    cursor.getString(cursor.getColumnIndexOrThrow("bUsername")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("weaponId1")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("weaponId2")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("spellId1")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("spellId2")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("helmetId")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("chestId")),
                    cursor.getInt(cursor.getColumnIndexOrThrow("pantsId"))
            );
        }
        cursor.close();
        return b;
    }

    public void insertBuild(Build b)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        db.execSQL("INSERT INTO " + builds_table_name + " (name, bUsername, weaponId1, weaponId2, spellId1, spellId2, helmetId, chestId, pantsId) VALUES ('" + b.name + "', '" + b.bUsername + "', '" + b.weaponId1 + "', '" + b.weaponId2 + "', '" + b.spellId1 + "', '" + b.spellId2 + "', '" + b.helmetId + "', '" + b.chestId + "', '" + b.pantsId +"');");

        db.close();

    }

    public void updateBuild(Build b)
    {
        SQLiteDatabase db = this.getWritableDatabase();

        db.execSQL("UPDATE " + builds_table_name + " SET name = '" + b.name + "'" + ", bUsername = '" + b.bUsername + "'" + ", weaponId1 = " + b.weaponId1 + ", weaponId2 = " + b.weaponId2 + ", spellId1 = " + b.spellId1 + ", spellId2 = " + b.spellId2 + ", helmetId = " + b.helmetId + ", chestId = " + b.chestId + ", pantsId = " + b.pantsId + " WHERE buildId = " + b.buildId + ";");

        db.close();
    }




}
