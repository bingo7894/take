package com.example.demo.Service;

import com.example.demo.Entity.Pet;
import com.example.demo.repository.PetRepository;

public class PetService {

    private final PetRepository petRepository;

    public PetService(PetRepository petRepository){
        this.petRepository = petRepository;
    }

    public void createNewPet(){
        Pet cat = new Pet();
        cat.setName(cat.getName());
        cat.setType(cat.getType());
        cat.setBreeds(cat.getBreeds());
        cat.setBirthYear(cat.getBirthYear());

        petRepository.save(cat);
    }

}
