package edu.pzks.security25.archer;

import jakarta.annotation.PostConstruct;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Service;
import java.util.List;


/*
    @author     PC
    @project    IntelliJ IDEA
    @class  ItemService
    @version 1.0.0
    @since 05.10.2025 - 21 - 21
*/
@Service
@AllArgsConstructor
public class ArcherService {

    private final ArcherRepository repository;

    private List<Archer> archers;

    @PostConstruct
    void init(){

        archers.add(new Archer("1","name1", "description" ));
        archers.add(new Archer("2","name2", "description2" ));
        archers.add(new Archer("3","name3", "description3" ));
        repository.saveAll(archers);

    }


    public List<Archer> getAll() {
        return repository.findAll();
    }

    public Archer getById(String id) {
        return repository.findById(id).orElse(null);
    }

    public void deleteById(String id) {
        repository.deleteById(id);
    }

    public Archer create(Archer archer) {
        return repository.save(archer);
    }

    public Archer update(Archer archer) {
        return repository.save(archer);
    }
}
