package com.ruoyi.web.controller.newModule;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import org.json.JSONObject;

public class IPLocationQuery {

    // 高德地图API Key，需要在高德开放平台申请
    private static final String API_KEY = "e0eb551929ee5e180f260cb11eb79e5c";

    public static void main(String[] args) {
        // 要查询的IP地址
        String ipAddress = "139.196.253.167";

        try {
            // 构造请求URL
            String requestUrl = "https://restapi.amap.com/v3/ip?ip=" + ipAddress + "&key=" + API_KEY;

            // 发送HTTP请求
            URL url = new URL(requestUrl);
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("GET");
            connection.connect();

            // 读取返回的JSON数据
            BufferedReader reader = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            StringBuilder response = new StringBuilder();
            String line;
            while ((line = reader.readLine()) != null) {
                response.append(line);
            }
            reader.close();

            // 解析JSON数据
            JSONObject jsonResponse = new JSONObject(response.toString());
            String status = jsonResponse.getString("status");
            String info = jsonResponse.getString("info");

            if ("1".equals(status) && "OK".equals(info)) {
                String province = jsonResponse.getString("province");
                String city = jsonResponse.getString("city");
                String adcode = jsonResponse.getString("adcode");
                String rectangle = jsonResponse.getString("rectangle");

                System.out.println("查询结果：");
                System.out.println("省份： " + province);
                System.out.println("城市： " + city);
                System.out.println("行政区划代码： " + adcode);
                System.out.println("矩形区域范围： " + rectangle);
            } else {
                System.out.println("查询失败，原因： " + info);
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}