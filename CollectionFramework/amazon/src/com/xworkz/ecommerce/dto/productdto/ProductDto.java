package com.xworkz.ecommerce.dto.productdto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@ToString
@EqualsAndHashCode

public class ProductDto {

    private long productId;
    private String productName;
    private int stockQuantity;
    private double productPrice;
    private String warrantyDays;
    private float rating;
    private boolean inStock;

}
