package com.example.cis183_finalproject;

public class Armor
{
    Integer armorId;
    String name;
    String type;
    Integer weight;
    Integer protection;

    public Armor (Integer aId, String n, String t, Integer w, Integer p)
    {
        armorId = aId;
        name = n;
        type = t;
        weight = w;
        protection = p;
    }

    public Integer getArmorId() {
        return armorId;
    }

    public void setArmorId(Integer armorId) {
        this.armorId = armorId;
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

    public Integer getWeight() {
        return weight;
    }

    public void setWeight(Integer weight) {
        this.weight = weight;
    }

    public Integer getProtection() {
        return protection;
    }

    public void setProtection(Integer protection) {
        this.protection = protection;
    }

    @Override
    public String toString()
    {
        return name;
    }


}
