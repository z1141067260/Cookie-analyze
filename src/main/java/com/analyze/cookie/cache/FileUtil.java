package com.analyze.cookie.cache;

import com.alibaba.fastjson2.JSON;
import com.alibaba.fastjson2.JSONArray;
import com.alibaba.fastjson2.JSONObject;
import com.alibaba.fastjson2.JSONWriter;
import com.analyze.cookie.entity.FileEntity;
import com.analyze.cookie.entity.IPAddress;

import java.io.*;
import java.util.List;

public class FileUtil {

    String path = ClassLoader.getSystemResource("static/ipAddress.json").getPath();

    public List<IPAddress> getFileEntity() {
        JSONArray jsonArray = bufferedReaderToJSONArray(path);
        return JSON.parseArray(jsonArray.toJSONString(), IPAddress.class);
    }
    public void setFileEntity(List<FileEntity> fileEntity) {
        JSONArray array = new JSONArray();
        array.addAll(fileEntity);
        StringToBufferedReader(array.toJSONString(JSONWriter.Feature.PrettyFormat), path);
    }

    public List<IPAddress> getIPAddress() {
        JSONObject jsonObject = bufferedReaderToJSONObject(path);
        String array = jsonObject.getString("ipAddress");
        return JSON.parseArray(array, IPAddress.class);
    }

    public void setIPAddress(List<IPAddress> ipAddress) {
        JSONObject jsonObject = new JSONObject();
        JSONArray array = jsonObject.putArray("ipAddress");
        array.addAll(ipAddress);
        StringToBufferedReader(jsonObject.toJSONString(JSONWriter.Feature.PrettyFormat), path);
    }

    public JSONObject bufferedReaderToJSONObject(String filePath) {
        JSONObject jsonObject;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath));
            jsonObject = JSON.parseObject(bufferedReader);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return jsonObject;
    }

    public JSONArray bufferedReaderToJSONArray(String filePath) {
        JSONArray jsonArray;
        try {
            BufferedReader bufferedReader = new BufferedReader(new FileReader(filePath));
            jsonArray = JSON.parseArray(bufferedReader);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
        return jsonArray;
    }

    public void StringToBufferedReader(String data, String filePath) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(filePath))) {
            writer.write(data);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }


    public static void main(String[] args) {
        FileUtil fileBaseUtil = new FileUtil();
        List<IPAddress> ipAddressList = fileBaseUtil.getIPAddress();
        fileBaseUtil.setIPAddress(ipAddressList);
    }

}
