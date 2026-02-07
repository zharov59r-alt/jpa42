package jpa42.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.aop.target.LazyInitTargetSource;

import java.util.ArrayList;
import java.util.List;

@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "university", schema = "jdbc1")
@SequenceGenerator(name = "s_university_id", sequenceName = "s_university_id", schema="jdbc1", allocationSize = 1)
public class University {

    @Id
    @Column(name="id")
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "s_university_id")
    private Long id;

    @Column(name="name")
    private String name;

    @OneToMany(mappedBy = "university")
    @OrderBy("name")
    List<Student> students = new ArrayList<>();

    public University(String name) {
        this.name = name;
    }

    public void addStudent (Student student) {
        students.add(student);
    }

    @Override
    public String toString() {
        return "University{" +
                "id=" + id +
                ", name='" + name + '\'' +
                '}';
    }
}
