package edu.pzks.security25.archer;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

/*
    @author     PC
    @project    IntelliJ IDEA
    @class  ItemRepository
    @version 1.0.0
    @since 05.10.2025 - 21 - 19
*/
@Repository
public interface ArcherRepository extends MongoRepository<Archer, String> {
}
