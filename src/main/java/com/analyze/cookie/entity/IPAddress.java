package com.analyze.cookie.entity;

import java.io.Serializable;

public class IPAddress implements Serializable {

    private String ip;

    private String tag;

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    public String getTag() {
        return tag;
    }

    public void setTag(String tag) {
        this.tag = tag;
    }
}
