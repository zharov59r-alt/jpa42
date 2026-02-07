package jpa42;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.EntityTransaction;
import jpa42.entity.Student;
import jpa42.entity.University;
import lombok.Data;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Data
@Component
public class OneToMany {

    private final EntityManagerFactory entityManagerFactory;

    public void insert() {

        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {

            EntityTransaction transaction = entityManager.getTransaction();

            try {
                transaction.begin();

                University university = new University("first");
                Student student1 = new Student("a", "1", BigDecimal.valueOf(5));
                Student student2 = new Student("s", "2", BigDecimal.valueOf(5));
                Student student3 = new Student("d", "2", BigDecimal.valueOf(5));
                Student student4 = new Student("f", "2", BigDecimal.valueOf(5));

                student1.setUniversity(university);
                student2.setUniversity(university);
                student3.setUniversity(university);
                student4.setUniversity(university);


                entityManager.persist(university);
                entityManager.persist(student1);
                entityManager.persist(student2);
                entityManager.persist(student3);
                entityManager.persist(student4);

                transaction.commit();
            } catch (Exception e) {
                e.printStackTrace();
                if (transaction != null) transaction.rollback();
            }

        }

    }

    public void find() {

        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {


            University university = entityManager.find(University.class, 1);


            System.out.println(university);
            System.out.println(university.getStudents());

        }

    }

/*
    public void update() {

        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {

            EntityTransaction transaction = entityManager.getTransaction();
            Student student = null;

            try {
                transaction.begin();

                student = entityManager.find(Student.class, 4);
                Passport passport = new Passport("1", Color.BLACK);
                student.setPassport(passport);



                transaction.commit();
            } catch (Exception e) {
                if (transaction != null) transaction.rollback();
            }

            System.out.println(student);

        }

    }




    public void remove() {

        try (EntityManager entityManager = entityManagerFactory.createEntityManager()) {

            EntityTransaction transaction = entityManager.getTransaction();
            Student student = null;

            try {
                transaction.begin();

                student = entityManager.find(Student.class, 3);

                entityManager.remove(student);


                transaction.commit();
            } catch (Exception e) {
                if (transaction != null) transaction.rollback();
            }

            System.out.println(student);

        }

    }
*/

}
