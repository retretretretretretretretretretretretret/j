package com.sibsutis.devices;

import java.util.Objects;

public class Phone extends Device {
    public Phone(int id, int price) {
        super(id, null);
        setPrice(price);
    }

    public Phone(int id, int price, String ip) {
        super(id, ip);
        setPrice(price);
    }

    @Override
    public String getDeviceType() {
        return "Phone";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Phone)) return false;
        Phone that = (Phone) o;
        return getId() == that.getId()
                && getPrice() == that.getPrice()
                && Objects.equals(getIp(), that.getIp());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getPrice(), getIp());
    }
}
