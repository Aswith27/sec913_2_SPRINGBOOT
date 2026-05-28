package mth;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/auth")
@CrossOrigin
public class AuthController {

    @Autowired
    private UserRepository repo;

    @PostMapping("/register")
    public User register(@RequestBody User user) {
        return repo.save(user);
    }

    @PostMapping("/login")
    public String login(@RequestBody User user) {
        User u = repo.findByUsername(user.getUsername()).orElse(null);

        if (u != null && u.getPassword().equals(user.getPassword())) {
            return u.getRole();
        }

        return "INVALID";
    }
}