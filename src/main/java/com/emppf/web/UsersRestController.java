package com.emppf.web;

import com.emppf.dto.EntityMapper;
import com.emppf.dto.UsersDTO;
import com.emppf.dao.UsersRepository;
import com.emppf.model.Users;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/users")
@CrossOrigin("*")
public class UsersRestController {
    private final UsersRepository usersRepository;

    public UsersRestController(UsersRepository usersRepository) {
        this.usersRepository = usersRepository;
    }
    @GetMapping
    public List<UsersDTO> findAll() {
        return usersRepository.findAll().stream()
                .map(EntityMapper::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UsersDTO> findById(@PathVariable Long id) {
        return usersRepository.findById(id)
                .map(EntityMapper::toDTO)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public UsersDTO save(@RequestBody Users users) {
        return EntityMapper.toDTO(usersRepository.save(users));
    }


    @PutMapping("/{id}")
    public ResponseEntity<UsersDTO> update(
            @PathVariable Long id,
            @RequestBody Users users) {
        return usersRepository.findById(id)
                .map(u -> {
                    users.setId(id);
                    return ResponseEntity.ok(EntityMapper.toDTO(usersRepository.save(users)));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        usersRepository.deleteById(id);
        return ResponseEntity.ok().build();
    }



}
