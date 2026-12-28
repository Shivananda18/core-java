package com.xworkz.collections.ecommerce.dto;

import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.*;
import java.util.function.BinaryOperator;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class ProductRunner {

    public static void main(String[] args) {


        Set<ProductDto> productDtoList = new TreeSet<>();
        productDtoList.add(new ProductDto(4, "Hexa", "10/2/2026", "Samsung", 250000, 5, 1, 1));
        productDtoList.add(new ProductDto(2, "Galaxy S24", "12/3/2024", "Samsung", 45000, 8, 2, 2));
        productDtoList.add(new ProductDto(3, "iPhone 15", "22/11/2026", "Apple", 65000, 20, 1, 3));
        productDtoList.add(new ProductDto(1, "iPhone 16", "21/12/2023", "Apple", 75000, 4, 2, 2));

         List<String> productNames=productDtoList.stream().map(productName->productName.getName()).toList();
        System.out.println("productNames : "+productNames);

       int size= productDtoList.stream().map(productId->productId.getId()).collect(Collectors.toList()).size();
        System.out.println("size : "+size);

       Set<String> manufactureDates=productDtoList.stream().map(manufactureDate->manufactureDate.getManufacturer()).collect(Collectors.toSet());
        System.out.println("manufactureDates : "+manufactureDates);

        List<String> manufacturers=productDtoList.stream().map(manufacturer->manufacturer.getManufacturer()).collect(Collectors.toList());
        System.out.println("manufacturers : "+manufacturers);

        List<Double> getCostPerItem=productDtoList.stream().map( costPerItem->costPerItem.getCostPerItem()).collect(Collectors.toList());
        System.out.println("CostPerItems :"+getCostPerItem);

        List<Integer> discounts=productDtoList.stream().map(discount->discount.getDiscount()).unordered().collect(Collectors.toList());
        System.out.println("discounts : "+discounts);

        List<Integer> listOfQuantities=productDtoList.stream().map(quantity->quantity.getQuantity()).distinct().collect(Collectors.toList());
        System.out.println("listOfQuantities : "+listOfQuantities);


      List<Integer> listOfWarranty= productDtoList.stream().map(warranty->warranty.getQuantity()).collect(Collectors.toList());
        System.out.println("listOfWarranty : "+listOfWarranty);
/*

        //1. Print all product info
        for (ProductDto productDto : productDtoList) {
            System.out.println("all products : " + productDto);
        }
        //2. print all  name's of the product
        for (ProductDto productDto : productDtoList) {
            System.out.println("All product names : " + productDto.getName());
        }

        //3. Print all product where discount is greater than 10 %
        for (ProductDto productDto : productDtoList) {
            if (productDto.getDiscount() > 10) {
                System.out.println("get all products using discount is greater than 10 : " + productDto);
            }
            //4. Collect all product if warranty less than 3
            for (ProductDto productDto1 : productDtoList) {
                if (productDto1.getWarranty() < 3) {
                    System.out.println("Collect all product if warranty less than 3 :" + productDto1);
                }
            }
            //6. Collect all product if quantity > 5
            for (ProductDto productDto1 : productDtoList) {
                if (productDto1.getQuantity() > 5) {
                    System.out.println("Collect all product if quantity > 5 : " + productDto1);
                }
            }
// 7. Collect only manufacturer of all product
            for (ProductDto productDto1 : productDtoList) {
                System.out.println("Collect only manufacturer of all product : " + productDto1.getManufacturer());
            }


*/
/*
//9. get the product with lastest manufacturedDate
ProductDto latest=productDtoList.get(0) ;

for(ProductDto productDto1:productDtoList){
    LocalDate localDate=LocalDate.parse(productDto1.getManufacturedDate(), DateTimeFormatter.ofPattern("d/M/yyyy"));
    LocalDate localDate1=LocalDate.parse(latest.getManufacturedDate(), DateTimeFormatter.ofPattern("d/M/yyyy"));
    if (localDate.isAfter(localDate1)) {
        latest = productDto1;
    }
}*//*

        }
        //8. get the product with min discount
        int minDiscount=0;
        for(ProductDto productDto1:productDtoList){
          if(minDiscount==0 || productDto1.getDiscount()<minDiscount){
              minDiscount=productDto1.getDiscount();

          }
        }
        System.out.println("minimum discount : "+minDiscount);
        //10. get the product with max costPerItem
        double maxValue=0;
        for(ProductDto productDto1:productDtoList){

            if(maxValue==0 || productDto1.getCostPerItem()>maxValue){
                maxValue=productDto1.getCostPerItem();
            }
        }System.out.println("costPerItem :"+maxValue);
*/

    }
}


