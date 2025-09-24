package tech.zeta.springboot.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity @Table(name = "users") @Data @AllArgsConstructor @NoArgsConstructor @Setter
public class User {

    @Id @GeneratedValue(strategy = GenerationType.IDENTITY) @Column(name = "user_id") private long id;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getEmail() {
        return email;
    }

        @Column(name = "user_name", nullable = false)  private String name;
//    private String name;
    @Column(name = "user_email", unique = true, nullable = false) private String email;
//    private String email;

    public void setId(long id) {
        this.id = id;
    }
}
