package com.br.crud.services;
import java.util.List;
import com.br.crud.entities.User;
import com.br.crud.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.util.Optional;

@Service
public class UserService {

    @Autowired
    private UserRepository userRepository;

    public List<User> findAll() {
        return userRepository.findAll();
    }

    public User findById(Long id) {
        Optional<User> obj = userRepository.findById(id);
        return obj.orElse(null);
    }

    // Inserção
    public User insert(User user) {
        userRepository.save(user);
        return user;
    }

    // Deletar
    public void delete(Long id) {
        userRepository.deleteById(id);
    }

    // Atualizar
    // Atualizar
    public User update(Long id, User user) {

        User entity = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Usuário não encontrado"));
        updateUser(entity, user);
        return userRepository.save(entity);
    }

    private void updateUser(User entity, User user) {
        entity.setName(user.getName());
        entity.setEmail(user.getEmail());
        entity.setPassword(user.getPassword());
    }
}
