package com.ruoyi.web.controller.newModule;

import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;




public class tesst {
    public static void main(String[] args) {


        // 调用Python脚本
//        callPythonScript();

        // 发送HTTP请求到Flask服务器
        sendHttpRequest();

    }

    private static void callPythonScript() {
        try {
            // 构建运行Python脚本的命令
            ProcessBuilder processBuilder = new ProcessBuilder("python", "path/to/your_script.py");
            processBuilder.redirectErrorStream(true); // 将错误输出重定向到标准输出

            // 启动Python脚本
            Process process = processBuilder.start();

            // 读取Python脚本的输出
            BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
            String line;
            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

            // 等待Python脚本执行完成
            int exitCode = process.waitFor();
            System.out.println("Python script exited with code: " + exitCode);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void sendHttpRequest() {
        try {
            URL url = new URL("http://127.0.0.1:5000/predict");
            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
            connection.setRequestMethod("POST");
            connection.setDoOutput(true); // 允许输出请求体
            connection.setRequestProperty("Content-Type", "application/json"); // 设置请求头

            // 构造 JSON 请求体
//            String jsonInputString = "{\"method\":\"ARIMA\",\"data_path\":\"./dataset/Mydata/forecast/PV/1.csv\"}";
//            String jsonInputString = "{\"method\":\"Crossformer\",\"data_path\":\"./dataset/Mydata/rye_data1.csv\",\"target\":\"pv_production\"}";

            String method = "ARIMA";
            String dataPath = "./dataset/Mydata/rye_data1.csv";
            String target = "pv_production";
            String jsonInputString = "{\"method\":\"" + method + "\",\"data_path\":\"" + dataPath + "\",\"target\":\"" + target + "\"}";

            try (DataOutputStream wr = new DataOutputStream(connection.getOutputStream())) {
                wr.write(jsonInputString.getBytes(StandardCharsets.UTF_8));
            }

            // 发送请求并获取响应
            int responseCode = connection.getResponseCode();
            System.out.println("Response Code: " + responseCode);

            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
            String inputLine;
            StringBuilder response = new StringBuilder();
            while ((inputLine = in.readLine()) != null) {
                response.append(inputLine);
            }
            in.close();

            // 打印响应内容
            System.out.println("Response: " + response.toString());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }


//    private static void sendHttpRequest() {
//        try {
//            // 构建HTTP请求
//            URL url = new URL("http://127.0.0.1:5000/api/data2");
//            HttpURLConnection connection = (HttpURLConnection) url.openConnection();
//            connection.setRequestMethod("POST"); // 使用POST方法
//            connection.setDoOutput(true); // 允许发送请求体
//
//            // 如果需要发送JSON请求体，可以设置Content-Type和请求体
//            connection.setRequestProperty("Content-Type", "application/json");
//
//            // 示例：发送一个简单的JSON请求体
//            String jsonInputString = "{\"key\": \"value\"}";
//            try (java.io.OutputStream os = connection.getOutputStream()) {
//                byte[] input = jsonInputString.getBytes("utf-8");
//                os.write(input, 0, input.length);
//            }
//
//            // 发送请求并获取响应
//            connection.connect();
//            int responseCode = connection.getResponseCode();
//            System.out.println("Response Code: " + responseCode);
//
//            BufferedReader in = new BufferedReader(new InputStreamReader(connection.getInputStream()));
//            String inputLine;
//            StringBuilder response = new StringBuilder();
//            while ((inputLine = in.readLine()) != null) {
//                response.append(inputLine);
//            }
//            in.close();
//
//            // 打印响应内容
//            System.out.println("Response: " + response.toString());
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }

}
