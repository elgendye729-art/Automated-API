package com.eslam;

import io.restassured.path.json.JsonPath;


public class ComplexJson {

    public static void main(String[] args) {

        JsonPath js = new JsonPath(addplace.courseprice());

        int count = js.getInt("courses.size()");
        System.out.println(count);

        int amount = js.getInt("dashboard.purchaseAmount");
    System.out.println(amount);

    String title = js.getString("courses[0].title");
        System.out.println(title);
        // iterating over all course titles and print them

        for(int i=0 ; i<count ; i++){
            String coursetitles = js.getString("courses["+i+"].title");
            System.out.println(coursetitles);

            int price = js.getInt("courses["+i+"].price");
            System.out.println(price);
            // print no of copies sold by RPA course
            if(coursetitles.contains("RPA")){
                int copies = js.getInt("courses["+i+"].copies");
                System.out.println(copies);
                break;

            }
        }

    }
}
