package com.javatechie.service;

import com.javatechie.entity.IdType;
import com.javatechie.entity.MetroCard;
import org.springframework.beans.factory.annotation.Autowired;

import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.List;

public class AddMetroCard {

    public static List<MetroCard> addMetroCard(MetroCard metroCard){

        List<MetroCard> metroCardList = new ArrayList<>();
        metroCardList.add(metroCard);


        return metroCardList;
    }

    public static void main(String[] args) {
        MetroCard mc = new MetroCard();
        List<IdType> idTypeLists = new ArrayList<>();

        mc.setCardId("ABC122");
        mc.setName("JP");
        mc.setBalance(25.0);

        IdType idType = new IdType();

        idType.setType("PAN");
        idType.setIdentification("BCAP2348P3");

        idTypeLists.add(idType);
        mc.setUniIds(idTypeLists);
        List.of("Pan","BCAPFJEO33",
                "ADHAR");

        //addMetroCard(mc);
        System.out.println(addMetroCard(mc));
    }
}
