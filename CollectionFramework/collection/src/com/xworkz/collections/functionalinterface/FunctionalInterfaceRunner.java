package com.xworkz.collections.functionalinterface;

import com.sun.source.util.Plugin;

public class FunctionalInterfaceRunner {

    public static void main(String[] args) {

        A in = (a, b) -> {
            System.out.println(a + b);
        };
        in.ad(90, 89);

        Add add = () -> {
            System.out.println("Adding");
            return 0;
        };
        add.add();


        MobileContacts contact = (phone) -> {
            System.out.println("Contacts");
            return 876598765;
        };
        contact.contacts(87654678);


        Products products = (name, id) -> {
            System.out.println("Products");
            return "products";
        };
        products.productInfo("varsha", 2);


        Laptop laptop = (brand, price) -> {
            System.out.println("Laptop details");
            return "laptop";
        };
        laptop.laptopInfo("HP", 2000.00);


        Cloths cloths = (brand, isAvailable) -> {
            System.out.println("Cloth branding");
            return true;
        };
        cloths.cloths("Nyka", true);


        Furniture furniture = (id, name, price) -> {
            System.out.println("Furnitures");
            return 765456788;
        };
        furniture.furnitures(1, "kiran", 78008.00);


        VRLLogistics logistics = (name) -> {
            System.out.println("Logistics");
        };
        logistics.logistics("Trucks");


        Bakery bakery = (id, name) -> {
            System.out.println("Bakery info");
            return 200.00;
        };
        bakery.bakingInfo(1, "Iyengar bakery");


        University university = (usn, age) -> {
            System.out.println("Students info");

            return "VTU";
        };
        university.studentInfo("1Cg22cs120", 21);


        Gym gym = (name, fee) -> {
            System.out.println("Gym membership");
        };
        gym.health("Chest", 700);


        Consmetics cosmetics = (brand, isavail) -> {
            System.out.println("Cosmetics Products");
            return true;
        };
        cosmetics.isMakeUpDone("Mac", true);


        Restaurant restaurant = (id, location) -> {
            System.out.println("Restaurant");
            return "pooja Hotel";
        };
        restaurant.restaurant(11, "Davanagere");


        Movie movie = (id, price) -> {
            System.out.println("Movies info");
            return 0;
        };
        movie.movies(23, 900.00);


        BankAccount bankAccount = (accontNo, balance) -> {
            System.out.println("BankAccount details");
        };
        bankAccount.account(987687698, 80000.00);

        Book searchBook = (name, author) -> {
            return "Finding book by: " + name + " and authorName : " + author;
        };
        searchBook.searchBook("Ramayana", "Valmiki");

        Car carInfo = (model, price) -> {
            System.out.println("car info");
        };
        carInfo.carInfo("xyz", 2050000);

        Bat bat = (brand, amount) -> {
            System.out.println("cricket bat..");
        };
        bat.findBatInfo("MRF", 8000);

        MultiPlication multiPlication = (x, y) -> {
            double result = x * y;
            return result;
        };
        multiPlication.multiPly(150.00, 848.0);

        Subtraction subtraction = (a, b) -> {
            int result = a - b;
            return result;
        };
        subtraction.sub(500, 900);


        Modulus modulus = (x, y) -> {

            int result = x % y;
            return result;
        };
        modulus.mod(1500, 24);

        Museum museum = (name, location, price, startingTime) -> {
            System.out.println("museum info");
            System.out.println("name : " + name + " location : " + location + "price : " + price + "starting time : " + startingTime);

            return "museum details added";
        };
        museum.museumInfo("tyre", "mysore", 150.0, "10:00");

        Plumber save = (id, name, experience, age) -> {
            System.out.println("id : " + id + "plumber Name : " + name + "experience : " + experience + "plumber age : " + age);
            return "plumber details saved";
        };
        save.savePlumber(50, "ajay", "20 years", 23);

        Switch button = (onorOff) -> {
            if (onorOff == true)
                return true;
            return false;
        };
        button.onOff(true);

        Chair chair = (type) -> {
            System.out.println("type : " + type);
            return "chair";
        };
        chair.chair("plastic");

        Mobile mobile = (brandName) -> {
            System.out.println("brandName" + brandName);
        };
mobile.mobileInfo("Oppo");

paint paint=(color)->{
    System.out.println(color+"color");
    return "paint color";
};
paint.colors("blue");

Bus bus=(type)->{
    System.out.println(type+"type");
};
bus.bus("RedBus");

    }
}