package JPA_Hibernate.entity;

import jakarta.persistence.*;

@Entity
@Table(name = "Students")
public class Student {

    @Id
    @Column(name = "id")
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(name = "first_name")
    private String firstName;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "email")
    private String email;

    public String getFirstName() {
        return firstName;
    }

    public String getEmail() {
        return email;
    }
}
