package utils;

import config.UserModel;
import org.json.simple.JSONArray;
import org.json.simple.JSONObject;
import org.json.simple.parser.JSONParser;
import org.json.simple.parser.ParseException;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;

import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;

public class Utils {
    public static int randomGeneratedNumber(int min,int max){
        Double randomnumber=Math.random()*(max-min)+min;
        return (int)Math.round(randomnumber);
    }

    public static void saveData(UserModel usermodel) throws ParseException, IOException {
        String filepath="src/test/resources/users.json";
        JSONParser jsonParser=new JSONParser();
        JSONArray jsonArray= (JSONArray) jsonParser.parse(new FileReader(filepath));

        JSONObject jsonObject=new JSONObject();
        jsonObject.put("firstname",usermodel.getFirstname());
        jsonObject.put("lastname",usermodel.getLastname());
        jsonObject.put("email",usermodel.getEmail());
        jsonObject.put("password",usermodel.getPassword());
        jsonObject.put("phonenumber",usermodel.getPhonenumber());
        jsonObject.put("address",usermodel.getAddress());

        jsonArray.add(jsonObject);


        FileWriter fw=new FileWriter(filepath);
        fw.write(jsonArray.toJSONString());
        fw.flush();
        fw.close();



    }

    public static JSONObject readJsonData(String filepath) throws IOException, ParseException {
        JSONParser jsonParser=new JSONParser();
        JSONArray jsonArray= (JSONArray) jsonParser.parse(new FileReader(filepath));
        return  (JSONObject) jsonArray.get(jsonArray.size()-1);

    }

    public static void scrolldown(WebDriver driver,int px){
        JavascriptExecutor js= (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,"+px+");");
        }
    }




