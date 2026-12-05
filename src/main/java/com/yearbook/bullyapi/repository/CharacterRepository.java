package com.yearbook.bullyapi.repository;

import com.yearbook.bullyapi.model.Character;
import com.yearbook.bullyapi.model.Faction;
import com.yearbook.bullyapi.model.Gender;
import com.yearbook.bullyapi.model.Type;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;
import java.util.List;

public interface CharacterRepository extends JpaRepository<Character, Long> {

    Optional<Character> findByAlias(String alias);
    List<Character> findByFaction(Faction faction);
    List<Character> findByGender(Gender gender);
    List<Character> findByType(Type type);
    List<Character> findByFactionAndGender(Faction faction, Gender gender);
    List<Character> findByTypeAndFaction(Type type, Faction faction);
    List<Character> findByTypeAndGender (Type type, Gender gender);
    List <Character> findByTypeAndFactionAndGender(Type type, Faction faction, Gender gender);
}


