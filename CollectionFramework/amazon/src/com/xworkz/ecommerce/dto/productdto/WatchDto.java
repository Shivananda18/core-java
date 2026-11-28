package com.xworkz.ecommerce.dto.productdto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class WatchDto {

    private  String watchBrand;
    private  String colour;
    private  String displayType;
    private  String materialType;
    private  String watchMovementType;
    private  int itemWeightInGram;
    private String countryOfOrigin;
}
