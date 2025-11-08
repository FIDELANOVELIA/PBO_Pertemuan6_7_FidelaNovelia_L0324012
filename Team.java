/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package TugasStudent;

/**
 *
 * @author ASUS
 */
import java.util.ArrayList;
import java.util.List;

public class Team {
    private List<Student> members = new ArrayList<>();

    // Menambahkan anggota ke tim
    public void addMember(Student s) {
        members.add(s);
    }

    // Mengembalikan salinan list agar tidak bisa diubah langsung dari luar
    public List<Student> getMembers() {
        return new ArrayList<>(members);
    }

    @Override
    public String toString() {
        return "Anggota tim: " + members;
    }
}
