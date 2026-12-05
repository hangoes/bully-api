package com.yearbook.bullyapi.controller;

import com.yearbook.bullyapi.model.Character;
import com.yearbook.bullyapi.service.CharacterService;
import com.yearbook.bullyapi.model.Faction;
import com.yearbook.bullyapi.model.Gender;
import com.yearbook.bullyapi.model.Type;
import com.yearbook.bullyapi.model.Dialogue;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.apache.coyote.Response;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.http.ResponseEntity;
import java.util.Optional;
import java.util.List;


@RestController
@RequestMapping("/api/characters")
@CrossOrigin(origins = "http://localhost:4200")
public class CharacterController {
    private final CharacterService service;

    public CharacterController(CharacterService service){
        this.service = service;
    }

    @GetMapping
    public List<Character> getAll
            (
            @RequestParam(required = false) Faction faction,
            @RequestParam(required = false) Gender gender,
            @RequestParam(required = false) Type type
    ){

        if (type != null && faction != null && gender != null){
            return service.getByTypeAndFactionAndGender(type, faction, gender);
        }
        if (type != null && faction != null){
            return service.getByTypeAndFaction(type, faction);
        }

        if (type != null && gender != null){
            return service.getByTypeAndGender(type, gender);
        }

        if (faction != null && gender != null) {
            return service.getByFactionAndGender(faction, gender);
        }

        if (faction != null) {
            return service.getByFaction(faction);
        }

        if (gender != null) {
            return service.getByGender(gender);
        }

        if (type != null){
            return service.getByType(type);
        }

        return service.getAll();

    }

    @GetMapping("/{alias}")
    public ResponseEntity<Character> getByAlias(@PathVariable("alias") String alias){
        Optional<Character> result = service.getByAlias(alias);

        if(result.isPresent()){
            return ResponseEntity.ok(result.get());
        } else {
            return ResponseEntity.notFound().build();
        }
    }

    @GetMapping("/{alias}/dialogues")
    public ResponseEntity<List<Dialogue>> getDialogues(
            @PathVariable("alias") String alias) {

        Optional<Character> result = service.getByAlias(alias);

        if (result.isPresent()){
            return ResponseEntity.ok(result.get().getDialogues());
        }

        return ResponseEntity.notFound().build();
    }
}
