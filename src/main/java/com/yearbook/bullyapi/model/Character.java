package com.yearbook.bullyapi.model;

import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;

@Entity
@Table(name = "characters")

public class Character {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String alias;

    @Column(nullable = false)
    private String name;

    private String imageUrl;

    @Column(columnDefinition = "TEXT")
    private String description;

    @OneToMany(mappedBy = "character")
    private List<Dialogue> dialogues = new ArrayList<>();

    @Enumerated(EnumType.STRING)
    private Faction faction;

    @Enumerated(EnumType.STRING)
    private Gender gender;

    @Enumerated(EnumType.STRING)
    @Column(name = "character_type")
    private Type type;

    //constructor nulo
    public Character(){}

    //getters e setters

    public Type getType(){
        return type;
    }

    public void setType(Type type){
        this.type = type;
    }
    public Long getId(){
        return id;
    }

    public String getAlias(){
        return alias;
    }

    public void setAlias(String alias){
        this.alias = alias;
    }

    public String getName(){
        return name;
    }

    public void setName(String name){
        this.name = name;
    }

    public String getImageUrl(){
        return imageUrl;
    }

    public void setImageUrl(String imageUrl){
        this.imageUrl = imageUrl;
    }

    public String getDescription(){
        return description;
    }

    public void setDescription(String description){
        this.description = description;
    }

    public List<Dialogue> getDialogues(){
        return dialogues;
    }

    public void setDialogues(List<Dialogue> dialogues){
        this.dialogues = dialogues;
    }
}
