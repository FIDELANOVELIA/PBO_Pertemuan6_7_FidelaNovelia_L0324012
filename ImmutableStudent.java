/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasStudent;

/**
 *
 * @author ASUS
 */
public final class ImmutableStudent {
    private final String name;
    private final int score;

    // Konstruktor dengan validasi
    public ImmutableStudent(String name, int score) {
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

    // Mengembalikan objek baru dengan nilai score yang ditambah
    public ImmutableStudent withAddedScore(int delta) {
        int newScore = this.score + delta;
        if (newScore > 100) newScore = 100;
        if (newScore < 0) newScore = 0;
        return new ImmutableStudent(this.name, newScore);
    }

    @Override
    public String toString() {
        return name + " (" + score + ")";
    }
}
