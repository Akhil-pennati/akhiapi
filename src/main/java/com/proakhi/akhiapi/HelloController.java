package com.proakhi.akhiapi;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
public class HelloController {
    @Autowired
    private JwtUtil jwtUtil;
    @Autowired
    private UserRepository userRepository;
    @Autowired
    private PasswordEncoder passwordEncoder;
    @GetMapping("/akhil")
    public String helloakhil(){
        return "hey Akhil. you just made a api run☠️";
    }

    @GetMapping("/college")
    public String mycollege(){
        return "I Am From VRSEC";
    }

    @PostMapping("/user")
    public User createUser(@RequestBody User user){
        user.setPassword(passwordEncoder.encode(user.getPassword()));
        return userRepository.save(user);
    }
    @GetMapping("/users")
        public List<User> getAllUsers () {
            return userRepository.findAll();
        }
    @GetMapping("/users/{id}")
    public Optional<User> getUserById(@PathVariable int id){
        return userRepository.findById(id);
    }
    @DeleteMapping("/users/{id}")
    public String deleteUserById(@PathVariable int id){
        userRepository.deleteById(id);
                return "user deleted successfully";
    }
    @PutMapping("/users/{id}")
    public User updateuser (@PathVariable int id, @RequestBody User user){
        user.setId(id);
        return userRepository.save(user);
    }
    @PostMapping("/login")
    public String login(@RequestBody User user) {
        Optional<User> existingUser = userRepository.findByEmail(user.getEmail());
        if(existingUser.isPresent()) {
            if(passwordEncoder.matches(user.getPassword(), existingUser.get().getPassword())) {
                return jwtUtil.generateToken(user.getEmail());
            } else {
                return "wrong password";
            }
        } else {
            return "email not found!";
        }
    }
}
