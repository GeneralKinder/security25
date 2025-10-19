package edu.pzks.security25.archer;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import java.util.List;


/*
    @author     PC
    @project    IntelliJ IDEA
    @class  ItemRestController
    @version 1.0.0
    @since 05.10.2025 - 21 - 24
*/
@RestController
@RequestMapping("/api/v1/archers")
@AllArgsConstructor
public class ArcherRestController {

    private final ArcherService service;

//    @GetMapping
//    public List<Archer> getItems() {
//        return service.getAll();
//    }

    @GetMapping("/{id}")
    public Archer getOneItem(@PathVariable String id) {
        return service.getById(id);
    }

    @DeleteMapping("/{id}")
    public void delete(@PathVariable String id) {
        service.deleteById(id);
    }


    @PostMapping
    public Archer createArcher(@RequestBody Archer archer) {
        return service.create(archer);
    }

    @PutMapping
    public Archer update(@RequestBody Archer archer) {
        return service.update(archer);
    }

    @GetMapping("user")
    public String HelloUser(){
        return "hello user";
    }

    @GetMapping("admin")
    public String HelloAdmin(){
        return "Hello Admin!";
    }

    @GetMapping("uncknow")
    public String HelloUncknow(){
        return "Hello Uncknow!";
    }
}

