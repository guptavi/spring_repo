package com.javatechie.entity;

public class IdType{
    String type;
    String identification;

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getIdentification() {
        return identification;
    }

    public void setIdentification(String identification) {
        this.identification = identification;
    }

    @Override
    public String toString() {
        return "IdType{" +
                "type='" + type + '\'' +
                ", identification='" + identification + '\'' +
                '}';
    }
}
