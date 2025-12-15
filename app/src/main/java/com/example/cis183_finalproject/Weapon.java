package com.example.cis183_finalproject;

public class Weapon
{
    //will hold info about a Weapon from the Weapons table
    Integer weaponId;
    String name;
    String type;
    Integer damage;
    String damageType;
    Integer weight;

    public Weapon (Integer wId, String n, String t, Integer d, String dt, Integer w)
    {
        weaponId = wId;
        name = n;
        type = t;
        damage = d;
        damageType = dt;
        weight = w;
    }

    public Integer getWeaponId() {
        return weaponId;
    }

    public void setWeaponId(Integer weaponId) {
        this.weaponId = weaponId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public Integer getDamage() {
        return damage;
    }

    public void setDamage(Integer damage) {
        this.damage = damage;
    }

    public String getDamageType() {
        return damageType;
    }

    public void setDamageType(String damageType) {
        this.damageType = damageType;
    }

    public Integer getWeight() {
        return weight;
    }

    public void setWeight(Integer weight) {
        this.weight = weight;
    }

    @Override
    public String toString()
    {
        return name;
    }
}
