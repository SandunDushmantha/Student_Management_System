package lk.sandun.studentmanagerpro.entity;

import jakarta.persistence.*;
import jakarta.json.bind.annotation.JsonbTransient;
import java.io.Serializable;
import java.util.List;

@Entity
@Table(name = "subject")
public class Subject implements Serializable {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private int id;

    @Column(length = 45)
    private String name;

    @OneToMany(mappedBy = "subject", fetch = FetchType.LAZY)
    @JsonbTransient
    private List<Student> student;

    public Subject() {}

    public int getId() { return id; }
    public void setId(int id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public List<Student> getStudent() { return student; }
    public void setStudent(List<Student> student) { this.student = student; }
}