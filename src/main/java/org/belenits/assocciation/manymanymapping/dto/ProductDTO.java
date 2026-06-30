package org.belenits.assocciation.manymanymapping.dto;

import lombok.*;

import java.util.List;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductDTO {

    private Integer prodId;
    private String prodName;
    private String prodCategory;
    private Double prodPrice;
    private boolean isActive;

}
