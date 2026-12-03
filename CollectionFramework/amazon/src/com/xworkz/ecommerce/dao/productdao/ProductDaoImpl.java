package com.xworkz.ecommerce.dao.productdao;

import com.xworkz.ecommerce.dto.productdto.MobileDto;
import com.xworkz.ecommerce.dto.productdto.ProductDto;
import com.xworkz.ecommerce.dto.productdto.ClothDto;
import com.xworkz.ecommerce.dto.productdto.WatchDto;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import static java.sql.DriverManager.getConnection;

public class ProductDaoImpl implements ProductDao {

    @Override
    public boolean addProduct(ProductDto productDto) {
        boolean isadded = false;


        try(Connection connection=getConnection(); Statement statement=getConnection().createStatement()) {
            Class.forName("com.mysql.cj.jdbc.Driver");
          // Statement statement = getConnection().createStatement();
            String createTable = "create table if not exists amazon_table(" + "id int primary key auto_increment," +
                    "product_id int," +
                    "product_name varchar(20)," +
                    "product_price double," +
                    "product_quantity int," +
                    "product_warranty_days varchar(15)," +
                    "product_rating float," +
                    "product_in_stock boolean)";
            statement.execute(createTable);
            Statement statement1 =getConnection().createStatement();
            String sql="insert into amazon_table(product_id,product_name,product_price,product_quantity,product_warranty_days,product_rating,product_in_stock) values("+productDto.getProductId()+",+'"+productDto.getProductName()+"',"+productDto.getProductPrice()+","+productDto.getStockQuantity()+",+'"+productDto.getWarrantyDays()+"',"+productDto.getRating()+","+productDto.isInStock()+")";
            statement1.execute(sql);
            getConnection().close();
        }catch (SQLException | ClassNotFoundException e) {
            e.printStackTrace();
            throw new RuntimeException();
        }
return isadded;
    }



    @Override
    public boolean addCloth(ClothDto clothDto) {

        try{
            Statement statement=getConnection().createStatement();
            String createTable="create table if not exists cloth_info(" +"id int primary key auto_increment," +
                    "cloth_asin varchar(20),"+
                    "cloth_brand varchar(25),"+
                    "cloth_category varchar(25),"+
                    "cloth_price double,"+
                    "cloth_warranty varchar(10),"+
                    "cloth_color varchar(20)"+
                    ")";

            boolean result=statement.execute(createTable);
            Statement statement1=getConnection().createStatement();
            String sql="insert into cloth_info(cloth_asin,cloth_brand,cloth_category,cloth_price,cloth_warranty,cloth_color) values('"+clothDto.getAsin()+"','"+clothDto.getClothBrand()+"','"+clothDto.getClothCategory()+"',"+clothDto.getClothPrice()+",'"+clothDto.getWarranty()+"','"+clothDto.getColour()+"')";
            boolean result1=statement1.execute(sql);
            getConnection().close();

            if(result==true && result1==true){
                System.out.println("table is created");
            }else{
                System.out.println("table not created");
            }
            getConnection().close();
        }catch (SQLException e){
            e.printStackTrace();
            throw new RuntimeException();
        }
        return true;
    }
    @Override
    public void addWatch(WatchDto watchDto) {

        String url="jdbc:mysql://localhost:3306/amazon_db";
        String userName="root";
        String password="Shivu@2003";
        try{
            Class.forName("com.mysql.cj.jdbc.Driver");
            Connection connection=DriverManager.getConnection(url,userName,password);
            java.sql.Statement statement =connection.createStatement();
            String creatTable="create table if not exists watch_info(" +
                    "id int primary key auto-increment," +
                    "watch_brand varchar(20)," +
                    "watch_colour varchar(10)," +
                    "watch_display_type varchar(10)," +
                    "material_type varchar(10)," +
                    "watch_movementType varchar(10)," +
                    "item_Weight_In_Gram int," +
                    "country_of_origin varchar(10)"+
                    ")";
            statement.execute(creatTable);

            Statement statement1=connection.createStatement();
            String insert="insert into watch_info (watch_brand,watch_colour,watch_display_type,material_type,watch_moment_type,item_Weight_In_Gram,country_of_origin)values('"+watchDto.getWatchBrand()+"','"+watchDto.getColour()+"','"+watchDto.getDisplayType()+"','"+watchDto.getMaterialType()+"','"+watchDto.getWatchMovementType()+"',"+watchDto.getItemWeightInGram()+",'"+watchDto.getCountryOfOrigin()+"')";
            statement1.execute(insert);
            statement1.close();
            connection.close();
        }catch (ClassNotFoundException e){
            e.printStackTrace();
            throw new RuntimeException(e);
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }
    public void addMobile(MobileDto mobileDto){

        String url="jdbc:mysql://localhost:3306/amazon_db";
        String userName="root";
        String password="Shivu@2003";
        try{
            Class.forName("com.sql.cj.jdbc.Driver");
            Connection connection=DriverManager.getConnection(url,userName,password);
            Statement statement =connection.createStatement();
            String createTable="create table if no exists mobile_info(" +
                    "id int primary key auto_increment," +
                    "mobile_brand varchar(20)," +
                    "color varchar(10)," +
                    "mobile_price double," +
                    "mobile_os varchar(15)," +
                    "ram_size varchar(15)," +
                    "cpu_model varchar(15)," +
                    "cpu_speed varchar(10)"+
                    ")";
            statement.execute(createTable);

            Statement statement1=connection.createStatement();
            String query="insert into mobile_info(mobile_brand,color,mobile_price,mobile_os,ram_size,cpu_model,cpu_speed) values('"+mobileDto.getMobileBrand()+"',"+mobileDto.getMobilePrice()+",'"+mobileDto.getMobileOS()+"','"+mobileDto.getRamSize()+"','"+mobileDto.getCpuModel()+"','"+mobileDto.getCpuSpeed()+"')";
            statement1.execute(query);
            connection.close();

        }catch (ClassNotFoundException e){
            e.printStackTrace();
            throw new RuntimeException(e);
        }catch (SQLException e){
            e.printStackTrace();
            throw new RuntimeException(e);
        }
    }




    @Override
    public List<ProductDto> getProductData() {
        List<ProductDto> productDtos=new ArrayList<ProductDto>();
Statement statement=null;
        try{
        statement =getConnection().createStatement();
      String selectQuery="select * from amazon_table";
      ResultSet row =statement.executeQuery(selectQuery);

while(row.next()) {

    ProductDto productDto=new ProductDto();
row.getInt(1);
   productDto.setProductId(row.getInt(2));
    productDto.setProductName(row.getString(3));
    productDto.setProductPrice(row.getDouble(4));
    productDto.setStockQuantity(row.getInt(5));
    productDto.setWarrantyDays(row.getString(6));
    productDto.setRating(row.getFloat(7));
    productDto.setInStock(row.getBoolean(8));



    productDtos.add(productDto);
}

        }catch (SQLException e){
            e.printStackTrace();
        throw new RuntimeException();
        }
        finally {
            try {
                getConnection().close();
                statement.close();

            }catch ( SQLException e){
               throw  new RuntimeException();
            }

        }
        return productDtos;
    }
    public Connection getConnection()throws SQLException {

        String url = "jdbc:mysql://localhost:3306/amazon_db";
        String userName="root";
        String password="Shivu@2003";

        Connection connection = DriverManager.getConnection(url, userName, password);
        return connection;
    }
}
