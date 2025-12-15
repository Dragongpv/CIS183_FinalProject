package com.example.cis183_finalproject;

public class Build
{
    //this will store a Build from the Builds table
    Integer buildId;
    String name;
    String bUsername;
    Integer weaponId1;
    Integer weaponId2;
    Integer spellId1;
    Integer spellId2;
    Integer helmetId;
    Integer chestId;
    Integer pantsId;

    public Build (Integer id, String n, String user, Integer wId1, Integer wId2, Integer sId1, Integer sId2, Integer hId, Integer cId, Integer pId)
    {
        buildId = id;
        name = n;
        bUsername = user;
        weaponId1 = wId1;
        weaponId2 = wId2;
        spellId1 = sId1;
        spellId2 = sId2;
        helmetId = hId;
        chestId = cId;
        pantsId = pId;

    }

    public Integer getBuildId() {
        return buildId;
    }

    public void setBuildId(Integer buildId) {
        this.buildId = buildId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getbUsername() {
        return bUsername;
    }

    public void setbUsername(String bUsername) {
        this.bUsername = bUsername;
    }

    public Integer getWeaponId1() {
        return weaponId1;
    }

    public void setWeaponId1(Integer weaponId1) {
        this.weaponId1 = weaponId1;
    }

    public Integer getWeaponId2() {
        return weaponId2;
    }

    public void setWeaponId2(Integer weaponId2) {
        this.weaponId2 = weaponId2;
    }

    public Integer getSpellId1() {
        return spellId1;
    }

    public void setSpellId1(Integer spellId1) {
        this.spellId1 = spellId1;
    }

    public Integer getSpellId2() {
        return spellId2;
    }

    public void setSpellId2(Integer spellId2) {
        this.spellId2 = spellId2;
    }

    public Integer getHelmetId() {
        return helmetId;
    }

    public void setHelmetId(Integer helmetId) {
        this.helmetId = helmetId;
    }

    public Integer getChestId() {
        return chestId;
    }

    public void setChestId(Integer chestId) {
        this.chestId = chestId;
    }

    public Integer getPantsId() {
        return pantsId;
    }

    public void setPantsId(Integer pantsId) {
        this.pantsId = pantsId;
    }
}

