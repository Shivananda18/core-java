package com.xworkz.ecommerce.dto.productdto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class MobileDto {

    private String mobileBrand;
    private  String color;
    private double mobilePrice;
    private  String mobileOS;
    private String ramSize;
    private String cpuModel;
    private  String cpuSpeed;
}
