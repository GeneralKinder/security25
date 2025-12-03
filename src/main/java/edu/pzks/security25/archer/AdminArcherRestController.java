package edu.pzks.security25.archer;

import lombok.AllArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/admin/archers")
@AllArgsConstructor
public class AdminArcherRestController {
    private final ArcherService service;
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

    @GetMapping("admin")
    public String HelloAdmin(){
        return "Hello Admin!";
    }


}
