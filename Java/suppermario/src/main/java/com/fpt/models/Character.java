package com.fpt.models;

public class Character {
    private String characterName;
    private int characterHealth;
    private int characterPower;

    public Character(String characterName, int characterHealth, int characterPower) {
        this.characterName = characterName;
        this.characterHealth = characterHealth;
        this.characterPower = characterPower;
    }

    public String getCharacterName() {
        return characterName;
    }

    public void setCharacterName(String characterName) {
        this.characterName = characterName;
    }

    public int getCharacterHealth() {
        return characterHealth;
    }

    public void setCharacterHealth(int characterHealth) {
        this.characterHealth = characterHealth;
    }

    public int getCharacterPower() {
        return characterPower;
    }

    public void setCharacterPower(int characterPower) {
        this.characterPower = characterPower;
    }

    // Getters and setters
    public void move() {
        System.out.println(characterName + " di chuyen ve phia truoc.");
    }
    public void jump() {
        System.out.println(characterName + " nhay len.");
    }
    public void attack() {
        System.out.println(characterName + " tan cong ke thu.");
    }
    
    
}
