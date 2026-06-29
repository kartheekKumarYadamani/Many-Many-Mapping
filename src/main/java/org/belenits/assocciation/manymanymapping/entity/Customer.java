package org.belenits.assocciation.manymanymapping.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;


@Entity
@NoArgsConstructor
@AllArgsConstructor
@Getter
@Setter
public class Customer{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer custId;
    private String custName;
    private String custEmail;
    private Integer custPhno;
    private String custLocation;
    private boolean isActive;

    @ManyToMany
    @JoinTable(
            name=("customer_products"),
            joinColumns=@JoinColumn(name="customer_id"),
            inverseJoinColumns = @JoinColumn(name="product_id")
    )
    private List<Product> products;


    @Override
    public String toString() {
        return "Customer{" +
                "custId=" + custId +
                ", custName='" + custName + '\'' +
                ", custEmail='" + custEmail + '\'' +
                ", custPhno=" + custPhno +
                ", custLocation='" + custLocation + '\'' +
                ", isActive=" + isActive +
                '}';
    }
}