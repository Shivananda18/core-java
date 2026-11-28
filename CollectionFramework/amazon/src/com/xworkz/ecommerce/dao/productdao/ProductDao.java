package com.xworkz.ecommerce.dao.productdao;

import com.xworkz.ecommerce.dto.productdto.MobileDto;
import com.xworkz.ecommerce.dto.productdto.ProductDto;
import com.xworkz.ecommerce.dto.productdto.ClothDto;
import com.xworkz.ecommerce.dto.productdto.WatchDto;

import java.util.List;

public interface ProductDao {

    boolean addProduct(ProductDto productDto);
    boolean addCloth(ClothDto clothDto);
    void addWatch(WatchDto watchDto);
    void addMobile(MobileDto mobileDto);

    List<ProductDto> getProductData();
}
