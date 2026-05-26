package com.ruoyi.newModule.controller;

import com.alibaba.fastjson2.JSONArray;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.List;

public class test4 {

    public static void main(String[] args) throws Exception {

        ArrayList<String> list = new ArrayList<>();
        list.add("Crossformer");
        list.add("./dataset/Mydata/forecast/PV/1.csv");
        //调用python
        CloseableHttpClient httpClient = HttpClients.createDefault();
        URIBuilder uriBuilder = new URIBuilder("http://127.0.0.1:5000/predict");
        HttpPost httpPost = new HttpPost(uriBuilder.build());

        // 创建JSON数组
        JSONArray jsonArray = new JSONArray(list);

        // 设置请求主体
        StringEntity entity = new StringEntity(jsonArray.toString());
        entity.setContentType("application/json");
        httpPost.setEntity(entity);

        String content_data = "";
        List<Double> result = new ArrayList<>();
        try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode == 200) {
                HttpEntity responseEntity = response.getEntity();
                if (responseEntity != null) {
                    String content = EntityUtils.toString(responseEntity);
                    content_data = content;
                    System.out.println("*****************************");
                    System.out.println(content);
                    System.out.println("*****************************");
                    String substring = content.substring(2, 528);
                    System.out.println("=======================");
                    System.out.println(substring);
                    System.out.println("=======================");

                    String[] split = substring.split(",");
                    String substring1 = "";
                    for (int i = 0; i < split.length; i++) {
                        substring1 = split[i].substring(1, 10);
                        result.add(Double.valueOf(substring1));
                        System.out.println(substring1);
                    }
                }
            } else {
                System.out.println("Error: " + statusCode);
            }
        } catch (IOException e) {
            e.printStackTrace();
            System.out.println(e);
        } finally {
            try {
                httpClient.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        }

    }
}
