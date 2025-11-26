package ru.filmorate.controller;
import ru.filmorate.exceptions.ValidationException;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import ru.filmorate.model.Film;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import ru.filmorate.utils.Variance;

@Slf4j
@RestController @RequestMapping("/films")
public class FilmController implements Variance {

    protected Map<Integer, Film> films = new HashMap<>();

    @GetMapping
    public List<Film> getAllFilms() {
        log.debug("Запрос на получение всех фильмов");
        List<Film> filmList = new ArrayList<>();
        filmList.addAll(this.films.values());
        return filmList;
    }

    @GetMapping("/films/{id}")
    public Film getFilmById(@RequestParam int id) {
        log.debug("Запрос на получение фильма:" + id);
        return this.films.get(id);
    }

    @PostMapping
    public void addFilm(@Valid @RequestBody Film film) {
        log.debug("Запрос на добавление фильма: {}", film);
        film.setReleaseDate(film.getReleaseDate());
        this.films.put(film.getId(), film);
        log.info("Добавлен фильм: " + this.films.get(film.getId()));
    }

    @PutMapping
    public void updateFilm(@Valid @RequestBody Film film) {
        log.debug("Запрос на изменение фильма: {}", film);
        Film oldFilm = this.films.get(film.getId());
        if (oldFilm == null) {
            log.error("Фильм " + film + "не найден");
            throw new ValidationException("Ошибка обновления");
        }
        Film newFilm = new Film(oldFilm.getId(),
                getVariant(film.getName(),oldFilm.getName()),
                getVariant(film.getDescription(),oldFilm.getDescription()),
                getVariant(film.getReleaseDate().toString(),oldFilm.getReleaseDate().toString()),
                getVariant(film.getDuration(), oldFilm.getDuration())
        );
        this.films.put(film.getId(), newFilm);
        log.info("Изменен фильм: " + this.films.get(film.getId()));
    }

}
