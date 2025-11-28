package uz.pdp.restaurantproject.model;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import uz.pdp.restaurantproject.model.base.AuditableEntity;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class Food extends AuditableEntity {

    private String name;

//    @Column(columnDefinition = "varchar(500)")
    private String description;

    private Double price;
    private String image; // fileId -> asdkljsadljksadljk
//    private Boolean inCart;

//    @Column(columnDefinition = "boolean default true")
    private Boolean active = true;

    private Integer totalAmount = 0;
}
