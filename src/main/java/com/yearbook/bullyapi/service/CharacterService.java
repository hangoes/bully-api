package com.yearbook.bullyapi.service;

import com.yearbook.bullyapi.model.Type;
import org.springframework.stereotype.Service;
import com.yearbook.bullyapi.repository.CharacterRepository;
import com.yearbook.bullyapi.model.Character;
import com.yearbook.bullyapi.model.Faction;
import com.yearbook.bullyapi.model.Gender;

import java.util.Optional;
import java.util.List;

@Service
public class CharacterService {
    private final CharacterRepository repository;

    public CharacterService(CharacterRepository repository){
        this.repository = repository;
    }

    public Optional<Character> getByAlias(String alias){
        return repository.findByAlias(alias);
    }

    public List<Character> getAll(){
        return repository.findAll();
    }

    public List<Character> getByFaction(Faction faction){
        return repository.findByFaction(faction);
    }
    public List<Character> getByGender(Gender gender){
        return repository.findByGender(gender);
    }
    public List<Character> getByType(Type type){ return repository.findByType(type); }
    public List<Character> getByTypeAndGender(Type type, Gender gender){ return repository.findByTypeAndGender(type, gender); }
    public List<Character> getByTypeAndFaction(Type type, Faction faction){ return repository.findByTypeAndFaction(type, faction);}
    public List<Character> getByTypeAndFactionAndGender(Type type, Faction faction, Gender gender){ return repository.findByTypeAndFactionAndGender(type, faction, gender);}

    public List<Character> getByFactionAndGender(Faction faction, Gender gender){
        return repository.findByFactionAndGender(faction, gender);
    }

}
