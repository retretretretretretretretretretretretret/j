package com.sibsutis.devices;

import com.sibsutis.Printable;

public abstract class Device implements Printable {
    private final int id;
    private int price;
    private String ip;

    public Device(int id, String ip) {
        this.id = id;
        this.ip = ip;
    }

    public int getId() {
        return id;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getIp() {
        return ip;
    }

    public void setIp(String ip) {
        this.ip = ip;
    }

    @Override
    public String print() {
        return String.format("%s{id=%d, price=%d, ip=%s}", getDeviceType(), id, price, ip);
    }

    public abstract String getDeviceType();
}
