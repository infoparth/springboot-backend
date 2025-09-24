package tech.zeta.springboot.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.stereotype.Service;
import tech.zeta.springboot.dto.UserRequest;
import tech.zeta.springboot.entity.User;
import tech.zeta.springboot.exception.UserNotFoundException;
import tech.zeta.springboot.repository.UserRepository;

import java.util.List;

@Service public class UserService {

    @Autowired private UserRepository userRepository;

    public User saveUser(User user){
        return userRepository.save(user);
    }

    public List<User> getAllUsers(){
        return userRepository.findAll();
    }

    public User getUserById(long id){
        return userRepository.findById(id).orElseThrow(() -> new UserNotFoundException("User with id: " + id + " not found"));
    }

    public User updateUser(long id, User user){
        getUserById(id);
        user.setId(id);
        return userRepository.save(user);
    }

    // delete user by id with exception handling
    public void deleteUserById(long id){
        try{
            getUserById(id);
            userRepository.deleteById(id);
        }catch (EmptyResultDataAccessException exception){
            throw new UserNotFoundException("User not found with id: "+ id);
        }
    }

    // Find user by email using custom query

    public User getUserByEmail(String email){
        return userRepository.findUserByEmail(email)
                .orElseThrow(() -> new UserNotFoundException("User with email: " + email + " not found :("));
    }

    // find users by name

    public List<User> getUsersByName(String name){
        List<User> users = userRepository.findByName(name);
        if(users.isEmpty()) throw new UserNotFoundException("User with name: " + name + " not found :(");
        return users;
    }


}
