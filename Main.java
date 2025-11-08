/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasStudent;

/**
 *
 * @author ASUS
 */
public class Main {
    public static void main(String[] args) {
        // Tes Student
        Student s1 = new Student("Fidela", 85);
        s1.addScore(10);
        s1.reduceScore(5);
        System.out.println("Student: " + s1);

        // Tes Team
        Team t = new Team();
        t.addMember(s1);
        t.addMember(new Student("Novelia", 92));
        System.out.println(t);

        // Tes ImmutableStudent
        ImmutableStudent im = new ImmutableStudent("Aldo", 78);
        ImmutableStudent im2 = im.withAddedScore(15);
        System.out.println("Immutable lama: " + im);
        System.out.println("Immutable baru: " + im2);
    }
}
