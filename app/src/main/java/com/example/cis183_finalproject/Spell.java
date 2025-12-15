package com.example.cis183_finalproject;

public class Spell
{
    //will hold a Spell from the Spells table
    Integer spellId;
    String name;
    String type;
    Integer damage;
    String damageType;
    Integer cost;

    public Spell (Integer sId, String n, String t, Integer d, String dt, Integer c)
    {
        spellId = sId;
        name = n;
        type = t;
        damage = d;
        damageType = dt;
        cost = c;
    }

    public Integer getSpellId() {
        return spellId;
    }

    public void setSpellId(Integer spellId) {
        this.spellId = spellId;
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

    public Integer getCost() {
        return cost;
    }

    public void setCost(Integer cost) {
        this.cost = cost;
    }

    @Override
    public String toString()
    {
        return name;
    }
}
