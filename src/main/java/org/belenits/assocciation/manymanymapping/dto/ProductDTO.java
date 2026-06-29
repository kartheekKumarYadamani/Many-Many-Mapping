package org.belenits.assocciation.manymanymapping.dto;

import lombok.*;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class ProductDTO {

    private Integer prodId;
    private String prodName;
    private String prodCategory;
    private Double prodPrice;

}
