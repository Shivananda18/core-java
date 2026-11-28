package com.xworkz.ecommerce.dto.productdto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ClothDto {

    private String asin;
    private String clothBrand;
    private String clothCategory;
    private double clothPrice;
    private  String warranty;
    private String colour;

}
