package com.xworkz.collections;

import com.xworkz.collections.dto.CountryDto;
import com.xworkz.collections.ecommerce.dto.ProductDto;

import javax.swing.text.html.HTMLDocument;
import java.util.*;

public class MapListRunner {

    public static void main(String[] args) {


        Map<String ,Integer> stringIntegerMap=new HashMap<>();
        stringIntegerMap.put("cloth",1);
        stringIntegerMap.put("watch",2);
        stringIntegerMap.put("shoes",3);
        stringIntegerMap.put("mobile",4);
        stringIntegerMap.put("laptop",5);
        stringIntegerMap.put("headPhone",6);
        stringIntegerMap.put("charger",7);
        stringIntegerMap.put("notebook",8);
        stringIntegerMap.put("pen",9);
        stringIntegerMap.put("pencil",10);
        stringIntegerMap.put("calculator",11);
        stringIntegerMap.put("stapler",12);
        stringIntegerMap.put("t-shirt",13);
        stringIntegerMap.put("jeans",14);
        stringIntegerMap.put("sneaker",15);
        stringIntegerMap.put("backpack",16);
        stringIntegerMap.put("water bottle",17);
        stringIntegerMap.put("blanket",18);
        stringIntegerMap.put("pillow",19);
        stringIntegerMap.put("trash bag",20);
        stringIntegerMap.put("shampoo",21);
        stringIntegerMap.put("toothPaste",22);
        stringIntegerMap.put("soap",23);
        stringIntegerMap.put("hand wash",24);
        stringIntegerMap.put("Sunscreen",25);
        stringIntegerMap.put("facial cleaner",26);
        stringIntegerMap.put("lip balm",27);
        stringIntegerMap.put("razor",28);

        System.out.println(stringIntegerMap);


        System.out.println(stringIntegerMap.get("shampoo"));
        System.out.println(stringIntegerMap.get("laptop"));
        System.out.println(stringIntegerMap.get("jeans"));
        int i=stringIntegerMap.get("facial cleaner");
        System.out.println(i);
        System.out.println(stringIntegerMap.get("lip balm"));
        int i1=stringIntegerMap.get("pen");
        System.out.println(i1);
        System.out.println(stringIntegerMap.get("hand wash"));
        System.out.println(stringIntegerMap.get("toothPaste"));
        System.out.println(stringIntegerMap.get("notebook"));
        System.out.println(stringIntegerMap.get("sneaker"));
        System.out.println(stringIntegerMap.get("calculator"));
        System.out.println(stringIntegerMap.get("stapler"));
        System.out.println(stringIntegerMap.get("mobile"));
        System.out.println(stringIntegerMap.get("trash bag"));
        System.out.println(stringIntegerMap.get("pencil"));
        System.out.println(stringIntegerMap.get("shoes"));
        System.out.println(stringIntegerMap.get("water bottle"));
        System.out.println(stringIntegerMap.get("headPhone"));
        System.out.println(stringIntegerMap.get("charger"));
        System.out.println(stringIntegerMap.get("Sunscreen"));
        System.out.println(stringIntegerMap.get("watch"));
        System.out.println(stringIntegerMap.get("backpack"));
        System.out.println(stringIntegerMap.get("pillow"));
        System.out.println(stringIntegerMap.get("blanket"));
        System.out.println(stringIntegerMap.get("soap"));
        System.out.println(stringIntegerMap.get("cloth"));
        System.out.println(stringIntegerMap.get("t-shirt"));
        int s=stringIntegerMap.get("razor");
        System.out.println(s);

        Map<Integer,String> map=new HashMap<>();
        map.put(1,"Rice");
        map.put(2,"bread");
        map.put(3,"milk");
        map.put(4,"eggs");
        map.put(5,"butter");
        map.put(6,"cheese");
        map.put(7,"yogurt");
        map.put(8,"tea");
        map.put(9,"coffee");
        map.put(10,"honey");
        map.put(11,"Olive oil");
        map.put(13,"pasta");
        map.put(14,"oats");
        map.put(15,"ghee");
        map.put(16,"curd");
        map.put(17,"horse");
        map.put(18,"bat");
        map.put(19,"ball");
        map.put(20,"rocket");

        String  string=map.get(1);
        System.out.println(string);
        System.out.println(map.get(2));
        System.out.println(map.get(3));
        System.out.println(map.get(4));
        System.out.println(map.get(5));
        System.out.println(map.get(6));
        System.out.println(map.get(7));
        System.out.println(map.get(8));
        System.out.println(map.get(9));
        System.out.println(map.get(10));
        System.out.println(map.get(11));
        System.out.println(map.get(12));
        System.out.println(map.get(13));
        String  s1=map.get(14);
        System.out.println(s1);
        String s2= map.get(15);
        System.out.println(s2);
        String s3=map.get(16);
        System.out.println(s3);
        String s4=map.get(16);
        System.out.println(s4);
        String s5=map.get(17);
        System.out.println(s5);
        String s6=map.get(18);
        System.out.println(s6);
        String s7=map.get(19);
        System.out.println(s7);
        String s8= map.get(20);
        System.out.println(s8);

        System.out.println(map);


        Map<Integer, ProductDto> map1=new HashMap<>();
        map1.put(1,new ProductDto(4, "Hexa", "10/2/2026", "Samsung", 250000, 5, 1, 1));
        map1.put(2, new ProductDto(72, "Galaxy S26 Ultra", "12/2/2026", "Samsung", 129999, 12, 1, 1));
        map1.put(3, new ProductDto(19, "iPhone 17 Pro", "15/2/2026", "Apple", 134900, 8, 1, 2));
        map1.put(4, new ProductDto(85, "MacBook Air M4", "18/2/2026", "Apple", 114900, 6, 2, 2));
        map1.put(5, new ProductDto(33, "Bravia XR OLED", "20/2/2026", "Sony", 185000, 4, 3, 3));
        map1.put(6, new ProductDto(9, "WH-1000XM6", "22/2/2026", "Sony", 29990, 25, 4, 3));
        map1.put(7, new ProductDto(61, "XPS 15", "25/2/2026", "Dell", 165000, 7, 2, 4));
        map1.put(8, new ProductDto(48, "ThinkPad X1 Carbon", "28/2/2026", "Lenovo", 158000, 9, 2, 5));
        map1.put(9, new ProductDto(94, "Pixel 10 Pro", "01/3/2026", "Google", 109999, 14, 1, 6));
        map1.put(10, new ProductDto(27, "ROG Zephyrus G16", "03/3/2026", "Asus", 195000, 5, 2, 7));
        map1.put(11, new ProductDto(53, "OnePlus 14", "05/3/2026", "OnePlus", 69999, 20, 1, 8));
        map1.put(12, new ProductDto(14, "iPad Pro 13", "07/3/2026", "Apple", 119900, 10, 5, 2));
        map1.put(13, new ProductDto(88, "Galaxy Tab S10", "09/3/2026", "Samsung", 85000, 11, 5, 1));
        map1.put(14, new ProductDto(39, "QuietComfort Ultra", "11/3/2026", "Bose", 35900, 18, 4, 9));
        map1.put(15, new ProductDto(76, "OLED C5 65-inch", "13/3/2026", "LG", 210000, 3, 3, 10));
        map1.put(16, new ProductDto(2, "Spectre x360", "15/3/2026", "HP", 142000, 6, 2, 11));
        map1.put(17, new ProductDto(67, "PlayStation 5 Pro", "17/3/2026", "Sony", 69990, 15, 6, 3));
        map1.put(18, new ProductDto(41, "Xbox Series X", "19/3/2026", "Microsoft", 54990, 12, 6, 12));
        map1.put(19, new ProductDto(91, "Surface Laptop 7", "21/3/2026", "Microsoft", 124999, 8, 2, 12));
        map1.put(20, new ProductDto(23, "EOS R6 Mark II", "23/3/2026", "Canon", 215995, 4, 7, 13));
        map1.put(21, new ProductDto(58, "Alpha 7 IV", "25/3/2026", "Sony", 242990, 5, 7, 3));
        map1.put(22, new ProductDto(7, "Z8 Mirrorless", "27/3/2026", "Nikon", 343995, 2, 7, 14));
        map1.put(23, new ProductDto(81, "AirPods Pro 3", "29/3/2026", "Apple", 24900, 30, 4, 2));
        map1.put(24, new ProductDto(36, "Galaxy Watch 8", "31/3/2026", "Samsung", 32999, 22, 8, 1));
        map1.put(25, new ProductDto(64, "Watch Ultra 3", "02/4/2026", "Apple", 89900, 9, 8, 2));
        map1.put(26, new ProductDto(11, "Fenix 8 Pro", "04/4/2026", "Garmin", 98990, 7, 8, 15));
        map1.put(27, new ProductDto(97, "Dyson V15 Detect", "06/4/2026", "Dyson", 65900, 10, 9, 16));
        map1.put(28, new ProductDto(45, "Airwrap Complete", "08/4/2026", "Dyson", 49900, 14, 9, 16));
        map1.put(29, new ProductDto(29, "Insta360 X4", "10/4/2026", "Insta360", 54990, 16, 7, 17));
        map1.put(30, new ProductDto(70, "Hero 13 Black", "12/4/2026", "GoPro", 44990, 19, 7, 18));
        map1.put(31, new ProductDto(16, "Mavic 3 Pro", "14/4/2026", "DJI", 219000, 4, 7, 19));
        map1.put(32, new ProductDto(83, "UltraSharp 32 4K", "16/4/2026", "Dell", 88000, 8, 10, 4));
        map1.put(33, new ProductDto(51, "Odyssey G9 OLED", "18/4/2026", "Samsung", 165000, 5, 10, 1));
        map1.put(34, new ProductDto(3, "MX Master 3S", "20/4/2026", "Logitech", 9995, 40, 11, 20));
        map1.put(35, new ProductDto(69, "Keychron Q1 Pro", "22/4/2026", "Keychron", 18999, 15, 11, 21));
        map1.put(36, new ProductDto(31, "Kindle Paperwhite", "24/4/2026", "Amazon", 16999, 25, 5, 22));
        map1.put(37, new ProductDto(99, "Sonos Arc Ultra", "26/4/2026", "Sonos", 99999, 6, 4, 23));
        map1.put(38, new ProductDto(21, "JBL Boombox 3", "28/4/2026", "JBL", 39999, 13, 4, 24));
        map1.put(39, new ProductDto(55, "Nothing Phone 3", "30/4/2026", "Nothing", 45999, 21, 1, 25));
        map1.put(40, new ProductDto(78, "Xiaomi 15 Ultra", "02/5/2026", "Xiaomi", 99999, 9, 1, 26));
        map1.put(41, new ProductDto(12, "Predator Helios 18", "04/5/2026", "Acer", 229999, 4, 2, 27));
        map1.put(42, new ProductDto(44, "Stealth 16 Studio", "06/5/2026", "MSI", 189990, 6, 2, 28));
        map1.put(43, new ProductDto(89, "Switch 2", "08/5/2026", "Nintendo", 42990, 17, 6, 29));
        map1.put(44, new ProductDto(25, "Steam Deck OLED", "10/5/2026", "Valve", 64990, 8, 6, 30));
        map1.put(45, new ProductDto(62, "Quest 3S", "12/5/2026", "Meta", 34999, 14, 6, 31));
        map1.put(46, new ProductDto(8, "Roomba Combo j9+", "14/5/2026", "iRobot", 119900, 5, 9, 32));
        map1.put(47, new ProductDto(74, "DeLonghi Magnifica", "16/5/2026", "DeLonghi", 74900, 7, 9, 33));
        map1.put(48, new ProductDto(37, "Bespoke AI Washer", "18/5/2026", "Samsung", 68000, 6, 9, 1));
        map1.put(49, new ProductDto(95, "InstaView Fridge", "20/5/2026", "LG", 175000, 3, 9, 10));
        map1.put(50, new ProductDto(18, "Neo QLED 8K", "22/5/2026", "Samsung", 320000, 2, 3, 1));


        System.out.println(map1.get(1));
        System.out.println(map1.get(2));
       ProductDto string1= map1.get(3);
        System.out.println(string1);
        ProductDto productDto=map1.get(4);
        System.out.println(productDto);
        ProductDto productDto1=map1.get(5);
        System.out.println(productDto1);
        ProductDto productDto2=map1.get(6);
        System.out.println(productDto2);
        com.xworkz.collections.ecommerce.dto.ProductDto productDto3 =map1.get(7);
        System.out.println(productDto3);
        ProductDto productDto4=map1.get(8);
        System.out.println(productDto4);

        ProductDto productDto5=map1.get(9);
        System.out.println(productDto5);
        ProductDto productDto6=map1.get(10);
        System.out.println(productDto6);
        ProductDto productDto7=map1.get(11);
        System.out.println(productDto7);
        ProductDto productDto8=map1.get(12);
        System.out.println(productDto8);
        ProductDto productDto9=map1.get(13);
        System.out.println(productDto9);
        System.out.println(map1.get(14));
        System.out.println(map1.get(15));
        System.out.println(map1.get(16));
        System.out.println(map1.get(17));
        System.out.println(map1.get(18));
        System.out.println(map1.get(19));
        System.out.println(map1.get(20));
        System.out.println(map1.get(21));
        System.out.println(map1.get(22));
        System.out.println(map1.get(23));
        System.out.println(map1.get(24));
        System.out.println(map1.get(25));
        System.out.println(map1.get(26));
        System.out.println(map1.get(27));
        System.out.println(map1.get(28));
        System.out.println(map1.get(29));
        System.out.println(map1.get(30));
        System.out.println(map1.get(31));
        System.out.println(map1.get(32));
        System.out.println(map1.get(33));
        System.out.println(map1.get(34));
        System.out.println(map1.get(35));
        System.out.println(map1.get(36));
        System.out.println(map1.get(37));
        System.out.println(map1.get(38));
        System.out.println(map1.get(39));
        System.out.println(map1.get(40));
        System.out.println(map1.get(41));
        System.out.println(map1.get(42));
        System.out.println(map1.get(43));
        System.out.println(map1.get(44));
        System.out.println(map1.get(45));
        System.out.println(map1.get(46));
        System.out.println(map1.get(47));
        System.out.println(map1.get(48));
        System.out.println(map1.get(49));
        System.out.println(map1.get(50));


        List<Integer> productDtoList=new ArrayList<>();
        productDtoList.add(65);
        productDtoList.add(45);

        Iterator itr=productDtoList.iterator();

      //productDtoList.add(100); //we can't added because one thread is processing
        while (itr.hasNext()){
          //  productDtoList.add(100); //we can't added here because already one thread is retrying data .
           Object m= itr.next();
        }
       boolean f= productDtoList.add(1000);
        System.out.println(f);
        System.out.println(productDtoList);

    }
}
