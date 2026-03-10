package in.ashokit.app.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.GenericGenerator;

import java.util.UUID;

@Entity
@NoArgsConstructor
@AllArgsConstructor
@Data
public class Product {
    @Id
//    @GeneratedValue(strategy = GenerationType.IDENTITY)
//    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "prd_seq")
    /*@SequenceGenerator(
            name = "prd_seq",   // logical name
            sequenceName = "product_sequence",
            allocationSize = 1  // Hibernate will fetch 1 value at a time
    )*/
   /* @GeneratedValue(strategy = GenerationType.TABLE, generator = "prd_table_gen")
    @TableGenerator(
            name = "prd_table_gen",
            table = "prd_id_generator",
            pkColumnName = "gen_name",
            valueColumnName = "gen_value",
            pkColumnValue = "prd_id",
            allocationSize = 1
    )*/
//    @GeneratedValue(strategy = GenerationType.UUID)
    @GenericGenerator(
            strategy = "in.ashokit.app.generator.ProductIDGenerator",
            name = "pid-generator"
    )
    @GeneratedValue(generator = "pid-generator")
    private String pid;
    private String pname;
    private Double price;
}
