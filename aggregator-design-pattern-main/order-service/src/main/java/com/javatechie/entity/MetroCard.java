package com.javatechie.entity;

import java.io.File;
import java.util.List;
import java.util.Objects;

public class MetroCard {
    String cardId;
    double balance;
    String name;
    List<IdType> uniIds;


    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public List<IdType> getUniIds() {
        return uniIds;
    }

    public void setUniIds(List<IdType> uniIds) {
        this.uniIds = uniIds;
    }


    public String getCardId() {
        return cardId;
    }

    public void setCardId(String cardId) {
        this.cardId = cardId;
    }

    @Override
    public int hashCode() {
        return Objects.hash(cardId, balance, name, uniIds);
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        MetroCard metroCard = (MetroCard) o;
        return Double.compare(balance, metroCard.balance) == 0 &&
                Objects.equals(cardId, metroCard.cardId) &&
                Objects.equals(name, metroCard.name) &&
                Objects.equals(uniIds, metroCard.uniIds);
    }


    //Got this wrong in JP Morgan interview

   /* @Override
    public boolean equals(Object obj){
        if(obj ==null || getClass()!=obj.getClass())
            return  false;

        MetroCard mc = (MetroCard)obj;
        return cardId!=null ? cardId.equals(mc.cardId) : mc.cardId ==null;
    }*/

    @Override
    public String toString() {
        return "MetroCard{" +
                "cardId='" + cardId + '\'' +
                ", balance=" + balance +
                ", name='" + name + '\'' +
                ", uniIds=" + uniIds +
                '}';
    }
}

