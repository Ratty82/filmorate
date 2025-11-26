package ru.filmorate.model;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Past;
import jakarta.validation.constraints.Pattern;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import lombok.ToString;

import java.time.LocalDate;


@Setter
@Getter
@ToString
@NoArgsConstructor
public class User {

    @NotNull
    private int id;

    @Email
    private String email;

    @Pattern(regexp = "\\S+")
    private String login;

    private String name;

    @Past
    private LocalDate birthday;

    public User(int id, String email, String login, String name, String birthday) {
        setId(id);
        setEmail(email);
        setLogin(login);
        setName(name);
        setBirthday(LocalDate.parse(birthday));
    }

    //name — необязательное поле; если пустое или null, использовать значение из поля login
    public void setName(String name) {
        this.name = validateUser(name, this.login);
    }

    public String validateUser(String name, String login) {
        if (name == null || name.isBlank()) {
            return login;
        }
        return name;
    }


}
