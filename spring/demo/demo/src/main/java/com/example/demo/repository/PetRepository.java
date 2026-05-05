package com.example.demo.repository;

import com.example.demo.Entity.Pet;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PetRepository extends JpaRepository<Pet,Long> {

    List<Pet> findByBreeds(String type);

    List<Pet> findByBreedsOrTypeOrderByNameAsc(String name,String type);

    List<Pet> findByBirthYearGreaterThan(int year);

    List<Pet> findByNameAndBreedsAndType(String name, String breeds, String type);

    @Query("SELECT p FROM Pet p WHERE p.name LIKE :name AND p.breeds = :breeds AND p.type = :type ")
    List<Pet> findByName(@Param("name")  String name, @Param("breeds") String breeds, @Param("type") String type);

    @Query(value = "SELECT * FROM Pet WHERE name LIKE '%:name%' AND breeds = :breeds AND type = :type", nativeQuery = true)
    List<Pet> findByName2(@Param("name") String name,
                          @Param("breeds") String breeds,
                            @Param("type") String type);
}
