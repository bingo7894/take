package com.example.demo.controller;

import com.example.demo.Entity.Pet;
import com.example.demo.repository.PetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/animal")
@RequiredArgsConstructor
public class AnimalController {

    private final PetRepository petRepository;

    private List<String> animalList = new ArrayList<>();

    @GetMapping
    public ResponseEntity<List<Pet>> show(){
        return ResponseEntity.ok(petRepository.findByBreeds("aaa"));
    }

    @PostMapping
    public ResponseEntity<String> createAnimal(@RequestBody String animal){
        animalList.add(animal);
        return ResponseEntity.status(HttpStatus.CREATED).body("Create Successfully");
    }

    @PutMapping("{id}")
    public ResponseEntity<?> editAnimal(@PathVariable int id, @RequestBody String animal){
        try{
            animalList.set(id,animal);
            return ResponseEntity.ok(animalList.get(id));
        }
        catch(IndexOutOfBoundsException e){
            return ResponseEntity.status(HttpStatus.FOUND).body("Failed");
        }
    }

    @DeleteMapping("{id}")
    public  ResponseEntity<String> removeAnimal(@PathVariable int id ){
        try{
            animalList.remove(id);
            return ResponseEntity.status(HttpStatus.OK).body("Delete successfully");
        }catch (IndexOutOfBoundsException e){
            return ResponseEntity.status(HttpStatus.FOUND).body("Failed");
        }
    }

}
