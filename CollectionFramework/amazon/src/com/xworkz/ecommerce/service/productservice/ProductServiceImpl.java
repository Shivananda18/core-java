package com.xworkz.ecommerce.service.productservice;

import com.xworkz.ecommerce.dao.productdao.ProductDao;
import com.xworkz.ecommerce.dao.productdao.ProductDaoImpl;
import com.xworkz.ecommerce.dto.productdto.MobileDto;
import com.xworkz.ecommerce.dto.productdto.ProductDto;
import com.xworkz.ecommerce.dto.productdto.ClothDto;
import com.xworkz.ecommerce.dto.productdto.WatchDto;

import java.util.List;

public class ProductServiceImpl implements ProductService {

    ProductDao productDao=new ProductDaoImpl();
    @Override
    public boolean addProduct(ProductDto productDto) {


productDao.addProduct(productDto);
        return false;
    }

    @Override
    public boolean addCloth(ClothDto clothDto) {
        productDao.addCloth(clothDto);
        return false;
    }
    @Override
    public  void addWatch(WatchDto watchDto){
        productDao.addWatch(watchDto);
    }

    @Override
    public void addMobile(MobileDto mobileDto) {
        productDao.addMobile(mobileDto);

    }

    @Override
    public List<ProductDto> getProductData() {

         return productDao.getProductData();


    }
}
