package com.xworkz.ecommerce;

import com.xworkz.ecommerce.controller.ProductController;
import com.xworkz.ecommerce.controller.UserController;
import com.xworkz.ecommerce.dto.productdto.MobileDto;
import com.xworkz.ecommerce.dto.productdto.ProductDto;
import com.xworkz.ecommerce.dto.userdto.UserDto;
import com.xworkz.ecommerce.dto.productdto.ClothDto;
import com.xworkz.ecommerce.dto.productdto.WatchDto;

import java.util.ArrayList;
import java.util.List;

public class AmazonRunner {

    public static void main(String[] args) {

//product dto
        ProductDto productDto=new ProductDto();
        productDto.setProductId(846595854);
        productDto.setProductName("fast_track");
        productDto.setStockQuantity(2);
        productDto.setProductPrice(1500.0);
        productDto.setWarrantyDays("2003-10-10");
        productDto.setRating(4.5f);
        productDto.setInStock(true);

        ProductDto productDto1=new ProductDto();
        productDto1.setProductId(54888451);
        productDto1.setProductName("peter England");
        productDto1.setStockQuantity(3);
        productDto1.setProductPrice(2500.0);
        productDto1.setWarrantyDays("2003-10-20");
        productDto1.setRating(4.6f);
        productDto1.setInStock(true);



//cloth dto
        ClothDto clothDto=new ClothDto();
        clothDto.setClothBrand("peter England");
        clothDto.setAsin("4849fgb5");
        clothDto.setClothCategory("Analog");
        clothDto.setClothPrice(15000);
        clothDto.setWarranty("1 years");
        clothDto.setColour("Black");

//watch dto
        WatchDto watchDto=new WatchDto();
        watchDto.setWatchBrand("fast Track");
        watchDto.setColour("Blue");
        watchDto.setDisplayType("Analog");
        watchDto.setMaterialType("metal");
        watchDto.setWatchMovementType("Quartz");
        watchDto.setItemWeightInGram(200);
        watchDto.setCountryOfOrigin("India");

        MobileDto mobileDto=new MobileDto();
        mobileDto.setMobileBrand("Vivo");
        mobileDto.setColor("Red");
        mobileDto.setMobilePrice(18500);
        mobileDto.setMobileOS("OriginOS 7");
        mobileDto.setRamSize("8 GB");
        mobileDto.setCpuModel("Snapdragon 7 Series");
        mobileDto.setCpuSpeed("2.8 GHz");


//userDto

        UserDto userDto=new UserDto();
        userDto.setUserEmail("shiva@gmail.com");
        userDto.setUserId(5114944);
        userDto.setRole("customer");
        userDto.setUserName("shiva");
        userDto.setAddress("Davanagere");
        userDto.setPassword("Shivu@2003");
        userDto.setUserMobileNumber(548);
        userDto.setPrimeNumber(true);

        //product controller
        ProductController productController=new ProductController();
        productController.addProduct(productDto);
        productController.addProduct(productDto1);
        productController.addCloth(clothDto);
        productController.addWatch(watchDto);
        productController.addMobile(mobileDto);

        productController.getProductData();

        UserController userController=new UserController();
        userController.addUser(userDto);
        userController.getUserData();
        userController.deleteUser();

        List<ProductDto> userDtos=productController.getProductData();
        System.out.println(userDtos.get(0));
        System.out.println(userDtos.get(1));

List<UserDto> deleteUser=new UserController().deleteUser();
        System.out.println(userController.deleteUser());

        userController.updateUser();









    }
}
