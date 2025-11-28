package uz.pdp.restaurantproject.model.base;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

//@MappedSuperclass
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class IdEntity {
//    @Id
    private String id =  UUID.randomUUID().toString();


    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }
}
