package uz.pdp.restaurantproject.model;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.telegram.telegrambots.meta.api.objects.Location;
import uz.pdp.restaurantproject.model.base.AuditableEntity;


@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
//@Entity
//@Table(name = "clients")
public class Client extends AuditableEntity {
    private String fullName;
    private String phone;

//    @Column(unique = true)
    private String chatId;

    private Location location;
}
