package com.eslam;


import io.restassured.path.json.JsonPath;
import org.testng.Assert;
import org.testng.annotations.Test;

public class SumAmount {

    @Test
    public void sumAmount(){

        int sum = 0;

        JsonPath js = new JsonPath(addplace.courseprice());
        int count = js.getInt("courses.size()");

        for(int i=0 ; i<count ; i++){
            int price = js.getInt("courses["+i+"].price");
            int copies = js.getInt("courses["+i+"].copies");
            int amount = price * copies;
            System.out.println(amount);

            sum+= amount;
        }
        System.out.println(sum);

        JsonPath jsonPath = new JsonPath(addplace.courseprice());
        int purchaseAmount = jsonPath.getInt("dashboard.purchaseAmount");
        System.out.println(purchaseAmount);

        Assert.assertEquals(sum , purchaseAmount);
    }




}
