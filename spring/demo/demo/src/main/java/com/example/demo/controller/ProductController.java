package com.example.demo.controller;

import org.slf4j.LoggerFactory;
import org.slf4j.Logger;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/product")
public class ProductController {

    private List<String> productList = new ArrayList<>(List.of("p1","p2","p3"));

    private static final Logger log = LoggerFactory.getLogger(ProductController.class);

    @GetMapping
    public ResponseEntity<List<String>> show(){
        return ResponseEntity.ok(productList);
    }

//    @PostMapping
//    public ResponseEntity<String> createProduct(@RequestBody String product){
//        productList.add(product);
//        return ResponseEntity.status(HttpStatus.CREATED).body("save product success");
//    }

    @PutMapping("{id}")
    public ResponseEntity<?> edit(@PathVariable int id,@RequestBody String body){
        try {
            productList.set(id-1,body);
            return ResponseEntity.ok(productList.get(id));
        }catch (IndexOutOfBoundsException e){
            log.error(e.getMessage());
            return  ResponseEntity.status(HttpStatus.NOT_FOUND).body("product not found");
        }
    }

    @DeleteMapping("{id}")
    public  ResponseEntity<String> deleteById(@PathVariable int id){
        try{
            productList.remove(id);
            return ResponseEntity.status(HttpStatus.OK).body("Product deleted successfully");
        }catch (IndexOutOfBoundsException e){
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body("product not found");
        }
    }

    @PostMapping
    public ResponseEntity<String> initials(@RequestParam String word){
        String[] array = word.split(" ");
        String result = array[0].substring(1) + array[1].substring(1);
        return ResponseEntity.ok(result);
    }

}
