package com.xworkz.collections.optional;

public class OptionalRunner {

    public static void main(String[] args) {

      /*  String name="Shiva";

        Optional<String> searchName=Optional.of(name);

        System.out.println("name : "+searchName);

       // String email=null;
//Optional<String> searchEmail=Optional.of(email);//( of ) returns value if it is there otherwise it returns nullPointerException method null pointer exception

        System.out.println("searchName : "+searchName);

        String userName=null;
        Optional<String> searchUserName=Optional.ofNullable(userName);//( ofNullable ) returns value if it is there otherwise it returns empty method null pointer exception

        System.out.println("searchUserName: "+searchUserName);

        String usn="4BD23CG414";
        Optional<String> searchUsn=Optional.empty();//it returns empty value whether it is there not.
        System.out.println("searchUsn : "+searchUsn);

*/

        Optional<String> optional=new Optional<>();
        java.util.Optional<String> optionalName =optional.getUserNameById(100);
      String  username= optionalName.orElse("user not found");
        System.out.println(username);
        System.out.println("userName : "+ optionalName);

    }
}
