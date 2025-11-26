package ru.filmorate.model;

import ru.filmorate.exceptions.ValidationException;
import jakarta.validation.constraints.*;
import lombok.*;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;

@Slf4j
@Getter
@Setter
@ToString
@NoArgsConstructor
public class Film {
    @NotNull
    private int id;

    @NotNull(message = "Название обязательно") @NotEmpty
    private String name;

    @Size(max = 200,message = "Длина поля не должна превышать 200 символов")
    private String description;

    private LocalDate releaseDate;

    @Positive @NotNull(message = "Длительность должна быть заполнена и не пустая")
    private int duration;

    public Film(int id, String name, String description, String releaseDate, int duration) {
        setId(id);
        setName(name);
        setDescription(description);
        setReleaseDate(LocalDate.parse(releaseDate));
        setDuration(duration);
    }

    public void setReleaseDate(LocalDate releaseDate) {
        this.releaseDate = validateReleaseDate(releaseDate);
    }

    public LocalDate validateReleaseDate(LocalDate releaseDate) {
        if (releaseDate.isBefore(LocalDate.of(1985,12,28) )) {
            log.error("Дата задана не верно " + releaseDate);
            throw new ValidationException("Ошибка валидации");
        }
        return releaseDate;
    }





}
