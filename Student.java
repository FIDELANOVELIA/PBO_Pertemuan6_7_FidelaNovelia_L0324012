/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasStudent;

/**
 *
 * @author ASUS
 */
public class Student {
    private String name;
    private int score;

    // Konstruktor dengan validasi nilai
    public Student(String name, int score) {
        if (score < 0 || score > 100) {
            throw new IllegalArgumentException("Score harus antara 0 dan 100");
        }
        this.name = name;
        this.score = score;
    }

    // Getter
    public String getName() {
        return name;
    }

    public int getScore() {
        return score;
    }

    // Tambah skor dengan batas maksimal 100
    public void addScore(int delta) {
        int newScore = this.score + delta;
        if (newScore > 100) newScore = 100;
        this.score = newScore;
    }

    // Kurangi skor dengan batas minimal 0
    public void reduceScore(int delta) {
        int newScore = this.score - delta;
        if (newScore < 0) newScore = 0;
        this.score = newScore;
    }

    @Override
    public String toString() {
        return name + " (" + score + ")";
    }
}
