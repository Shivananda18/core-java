package com.xworkz.ecommerce.service.productservice;

import com.xworkz.ecommerce.dto.productdto.MobileDto;
import com.xworkz.ecommerce.dto.productdto.ProductDto;
import com.xworkz.ecommerce.dto.productdto.ClothDto;
import com.xworkz.ecommerce.dto.productdto.WatchDto;

import java.util.List;

public interface ProductService {

    boolean addProduct(ProductDto productDto);
    boolean addCloth(ClothDto clothDto);
    void addWatch(WatchDto watchDto);
    void addMobile(MobileDto mobileDto);


    List<ProductDto> getProductData();

}
