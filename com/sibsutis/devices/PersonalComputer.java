package com.sibsutis.devices;

import java.util.Objects;

public class PersonalComputer extends Device {
    public PersonalComputer(int id, int price) {
        super(id, null);
        setPrice(price);
    }

    public PersonalComputer(int id, int price, String ip) {
        super(id, ip);
        setPrice(price);
    }

    @Override
    public String getDeviceType() {
        return "PersonalComputer";
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof PersonalComputer)) return false;
        PersonalComputer that = (PersonalComputer) o;
        return getId() == that.getId()
                && getPrice() == that.getPrice()
                && Objects.equals(getIp(), that.getIp());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getId(), getPrice(), getIp());
    }
}
