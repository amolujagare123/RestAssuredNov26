import io.restassured.path.json.JsonPath;

public class ComplexJson {

    public static void main(String[] args) {


        String respStr = "{\n" +
                "  \"dashboard\": {\n" +
                "    \"purchaseAmount\": 1162,\n" +
                "    \"website\": \"scriptinglogic.com\"\n" +
                "  },\n" +
                "  \"courses\": [\n" +
                "    {\n" +
                "      \"title\": \"Selenium Python\",\n" +
                "      \"price\": 50,\n" +
                "      \"copies\": 6\n" +
                "    },\n" +
                "    {\n" +
                "      \"title\": \"Cypress\",\n" +
                "      \"price\": 40,\n" +
                "      \"copies\": 4\n" +
                "    },\n" +
                "    {\n" +
                "      \"title\": \"RPA\",\n" +
                "      \"price\": 45,\n" +
                "      \"copies\": 10\n" +
                "    },\n" +
                "     {\n" +
                "      \"title\": \"Appium\",\n" +
                "      \"price\": 36,\n" +
                "      \"copies\": 7\n" +
                "    }\n" +
                "       \n" +
                "  ]\n" +
                "}\n";

        JsonPath jsonPath = new JsonPath(respStr);

        // 1. Print No of courses returned by API

        int size =  jsonPath.getInt("courses.size()");
        System.out.println("size="+size);
        // 2.Print Purchase Amount

        int purchaseAmount = jsonPath.getInt("dashboard.purchaseAmount");
        System.out.println("purchaseAmount="+purchaseAmount);

        // 3. Print Title of the first course

        String title1 = jsonPath.getString("courses[0].title");
        System.out.println("title1="+title1);

        // 4. Print All course titles and their respective Prices

        for (int i=0;i<size;i++)
        {
            String title = jsonPath.getString("courses["+i+"].title");
            System.out.println("title="+title);

            int price = jsonPath.getInt("courses["+i+"].price");
            System.out.println("price="+price);
        }


        //  5. Print no of copies sold by RPA Course
        for (int i=0; i<size; i++)
        {
            String title = jsonPath.getString("courses["+i+"].title");
         //   System.out.println("title="+title);
            if (title.equalsIgnoreCase("RPA"))
            {
                System.out.println("copies by RPA="+jsonPath.getInt("courses["+i+"].copies"));
            }
            }


        //  Verify if Sum of all Course prices matches with Purchase Amount

       // int purchaseAmount = jsonPath.getInt("dashboard.purchaseAmount");

        int sum = 0;
        for (int i=0;i<size;i++)
        {
            int copies = jsonPath.getInt("courses["+i+"].copies");
            int price = jsonPath.getInt("courses["+i+"].price");

            sum = sum + (copies*price);
        }

        System.out.println("purchaseAmount="+purchaseAmount);
        System.out.println("Total Price="+sum);
    }

}
