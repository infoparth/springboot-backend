package tech.zeta.springboot.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.zeta.springboot.entity.User;
import tech.zeta.springboot.service.UserService;

import java.util.List;

@RestController @RequestMapping("/users")
public class UserController {

    @Autowired private UserService userService;

    @GetMapping public ResponseEntity<List<User>> getAllUsers(){
        return  new ResponseEntity<>(userService.getAllUsers(), HttpStatus.OK);
    }

    @GetMapping("/{id}") public ResponseEntity<User> getUserById( @PathVariable long id){
        return  new ResponseEntity<>(userService.getUserById(id), HttpStatus.FOUND);
    }

    @PostMapping public ResponseEntity<User> createUser(@RequestBody User user){
        return new ResponseEntity<>(userService.saveUser(user), HttpStatus.CREATED);
    }

    @PutMapping("/{id}") public ResponseEntity<User> updateUser(@PathVariable long id, @RequestBody User user){
        return  new ResponseEntity<>(userService.updateUser(id, user), HttpStatus.OK);
    }

    @DeleteMapping("/{id}") public ResponseEntity<Void> deleteUser(@PathVariable long id){
        userService.deleteUserById(id);
        return new ResponseEntity<>(HttpStatus.NO_CONTENT);
    }

    @GetMapping("/by-email") public ResponseEntity<User> getUserByEmail(@RequestParam String email){
        return new ResponseEntity<>(userService.getUserByEmail(email), HttpStatus.FOUND);
    }

    @GetMapping("/by-name") public ResponseEntity<List<User>> getUserByName(@RequestParam String name){
        return new ResponseEntity<>(userService.getUsersByName(name), HttpStatus.FOUND);
    }

}
