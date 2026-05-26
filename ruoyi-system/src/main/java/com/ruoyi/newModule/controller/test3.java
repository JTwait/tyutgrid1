package com.ruoyi.newModule.controller;

import java.nio.ByteBuffer;
import java.util.UUID;

public class test3 {

    public static void main(String[] args) {

        UUID uuid = UUID.randomUUID();
        byte[] bytes = ByteBuffer.allocate(16).putLong(uuid.getMostSignificantBits()).putLong(uuid.getLeastSignificantBits()).array();
        long id = ByteBuffer.wrap(bytes).getLong();
        if (id < 0) {
            id = -id;
        }
        System.out.println(id);

    }
}
