package com.ruoyi.newModule.controller;

import com.alibaba.fastjson2.JSONArray;
import org.apache.http.HttpEntity;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpPost;
import org.apache.http.client.utils.URIBuilder;
import org.apache.http.entity.StringEntity;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.http.impl.client.HttpClients;
import org.apache.http.message.BasicHeader;
import org.apache.http.protocol.HTTP;
import org.apache.http.util.EntityUtils;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class test1 {

    public static void main(String[] args)  throws Exception {

        List<String> list = new ArrayList<>();
        list.add("optimize_pso");

        CloseableHttpClient httpClient = HttpClients.createDefault();
        URIBuilder uriBuilder = new URIBuilder("http://127.0.0.1:5000/optimize");
//        HttpGet httpGet = new HttpGet(uriBuilder.build());
        HttpPost httpPost = new HttpPost(uriBuilder.build());

//        // 创建一个 JSON 格式的请求体
//        String jsonBody = "{\"load\":[1],\"unit_cost\":[1],\"unit_profit\":[1],\"forecast_wt\":[1],\"forecast_pv\":[1]}";
//        StringEntity entity = new StringEntity(jsonBody, "UTF-8");
//        entity.setContentType(new BasicHeader(HTTP.CONTENT_TYPE, "application/json"));
//
//        httpPost.setEntity(entity);
        // 创建JSON数组
        JSONArray jsonArray = new JSONArray(list);

        // 设置请求主体
        StringEntity entity = new StringEntity(jsonArray.toString());
        entity.setContentType("application/json");
        httpPost.setEntity(entity);

        String content_data = "";
//        HttpPost httpGet = new HttpPost(uriBuilder.build());
        try (CloseableHttpResponse response = httpClient.execute(httpPost)) {
            int statusCode = response.getStatusLine().getStatusCode();
            if (statusCode == 200) {
                HttpEntity responseEntity  = response.getEntity();
//                HttpEntity entity  = response.getEntity();
                if (entity != null) {
                    String content = EntityUtils.toString(responseEntity);
                    content_data = content;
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


        System.out.println(content_data);
    }
}
