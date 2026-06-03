package com.emppf.web;

import com.emppf.dao.UsersRepository;
import com.emppf.model.Users;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class UsersRestController {
    private final UsersRepository usersRepository;

    public UsersRestController(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }
    @GetMapping
    public List<Users> findAll() {
        return usersRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Users> findById(@PathVariable Long id) {
        return usersRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public Users save(@RequestBody Users users) {
        return usersRepository.save(users);
    }


    @PutMapping("/{id}")
    public ResponseEntity<Users> update(
            @PathVariable Long id,
            @RequestBody Users users) {
        return usersRepository.findById(id)
                .map(u -> {
                    users.setId(id);
                    return ResponseEntity.ok(usersRepository.save(users));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        usersRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }



}
