package javaapplication4;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author rafaa
 */
public class player {
    public int finalScore;
    public int tipeSoal;
    public int diffLvl;
    public String nama;
    
    public player(){
        this.finalScore = 0;
        this.diffLvl = 0;
        this.tipeSoal = 0;
        this.nama = null;
             
    }
    
    public player(String nama, int difficulty, int score, int tipe){
        this.finalScore = score;
        this.diffLvl = 0;
        this.nama = nama;
        this.tipeSoal = tipe;
    }
    
    public void setNama(String nama){
        this.nama = nama;
    }
    
    public void setScore(int score){
        this.finalScore = score;
    }
    
    public void setDiff(String difficulty){
        this.diffLvl = 0;
    }
    
    public int getScore(){
        return this.finalScore;
    }
    
    public String getNama(){
        return this.nama;
    }
    
    public int getDiff(){
        return this.diffLvl;
    }
}
