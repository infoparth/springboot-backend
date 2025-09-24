package tech.zeta.springboot.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.web.bind.annotation.PathVariable;
import tech.zeta.springboot.entity.User;

import java.util.List;
import java.util.Optional;

@Repository public interface UserRepository extends JpaRepository<User, Long> {


    //Custom jpa query to find user by name
    @Query("SELECT u FROM User u WHERE u.name LIKE :name%")
    List<User> findByName(String name);

    // custom JPA query method
    @Query("SELECT u from User u WHERE u.email = :email")
    Optional<User> findUserByEmail(@Param("email") String email);


}

