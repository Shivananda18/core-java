package com.xworkz.collections.ecommerce.dto;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

import java.util.Comparator;

@Getter
@Setter
@ToString
@EqualsAndHashCode
public class ProductDto implements Comparable<ProductDto>{

    private int id;
    private String name;
    private String manufacturedDate;
    private String manufacturer;
    private double costPerItem;
    private int discount;
    private int quantity;
    private int warranty;


    public  ProductDto(int id, String name, String manufacturedDate, String manufacturer, double costPerItem, int discount, int quantity, int warranty){
        this.id=id;
        this.name=name;
        this.manufacturedDate=manufacturedDate;
        this.manufacturer=manufacturer;
        this.costPerItem=costPerItem;
        this.discount=discount;
        this.quantity=quantity;
        this.warranty=warranty;
    }
    @Override
    public int compareTo(ProductDto o){
        return this.getId()-o.getId();
    }


}

