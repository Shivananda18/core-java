package com.xworkz.ecommerce.controller;

import com.xworkz.ecommerce.dto.productdto.MobileDto;
import com.xworkz.ecommerce.dto.productdto.ProductDto;
import com.xworkz.ecommerce.dto.productdto.ClothDto;
import com.xworkz.ecommerce.dto.productdto.WatchDto;
import com.xworkz.ecommerce.service.productservice.ProductService;
import com.xworkz.ecommerce.service.productservice.ProductServiceImpl;

import java.util.List;

public class ProductController {

    ProductService productService=new ProductServiceImpl();
    public boolean addProduct(ProductDto productDto){


productService.addProduct(productDto);

        return true;
    }
    public boolean addCloth(ClothDto clothDto){

        productService.addCloth(clothDto);
        return true;
    }
    public  void addWatch(WatchDto watchDto){
        productService.addWatch(watchDto);
    }
    public void addMobile(MobileDto mobileDto){

        productService.addMobile(mobileDto);
    }
    public List<ProductDto> getProductData(){

        return productService.getProductData();
    }
}
