package ru.filmorate.controller;

import ru.filmorate.exceptions.ValidationException;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import ru.filmorate.model.User;
import org.springframework.web.bind.annotation.*;
import ru.filmorate.utils.Variance;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@RestController
@RequestMapping("/users")
public class UserController implements Variance {

    protected Map<Integer, User> users = new HashMap<>();

    @GetMapping
    public List<User> getAllUsers() {
        log.debug("Запрос на получение всех пользователей");
        List<User> userList = new ArrayList<>();
        userList.addAll(this.users.values());
        return userList;
    }

    @GetMapping("/users/{id}")
    public User getUserById(int id) {
        log.debug("Запрос на получение пользователя: " + id);
        return this.users.get(id);
    }

    @PostMapping
    public void addUser(@Valid @RequestBody User user) {
        log.debug("Запрос на добавление пользователя: " + user);
        user.setName(user.getName());
        this.users.put(user.getId(), user);
        log.info("Добавлен пользователь :" + this.users.get(user.getId()));
    }

    @PutMapping
    public void updateUser(@Valid @RequestBody User user) {
        log.debug("Запрос на изменение пользователя: " + user);
        User oldUser = this.users.get(user.getId());
        if (oldUser == null) {
            log.error("Пользователь " + user + "не найден");
            throw new ValidationException("Ошибка обновления");
        }
        User newUser = new User(user.getId(),
                getVariant(user.getEmail(), oldUser.getEmail()),
                getVariant(user.getLogin(), oldUser.getLogin()),
                getVariant(user.getName(), oldUser.getName()),
                getVariant(user.getBirthday().toString(),oldUser.getBirthday().toString())
        );
        this.users.put(oldUser.getId(), newUser);
        log.info("Пользовтаель обновлен" + this.users.get(newUser.getId()));
    }









}
