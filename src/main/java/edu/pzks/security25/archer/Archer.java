package edu.pzks.security25.archer;

/*
    @author     PC
    @project    IntelliJ IDEA
    @class  Object
    @version 1.0.0
    @since 05.10.2025 - 21.02
*/

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.domain.Auditable;

import java.time.LocalDateTime;

@Data
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
@ToString
public class Archer extends AuditMetaData {

    @Id
    private String id;
    private String name;
    private String description;


    public Archer(String description, String name) {
        this.description = description;
        this.name = name;
    }

    @Override
    public final boolean equals(Object o) {
        if (!(o instanceof Archer archer)) return false;

        return getId().equals(archer.getId());
    }

    @Override
    public int hashCode() {
        return getId().hashCode();
    }
}
