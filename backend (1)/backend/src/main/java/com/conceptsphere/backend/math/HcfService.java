package com.conceptsphere.backend.math;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class HcfService {

    public Map<String,Object> calculate(int a,int b){

        List<String> steps=new ArrayList<>();

        while(b!=0){
            steps.add(a+" % "+b+" = "+(a%b));
            int temp=b;
            b=a%b;
            a=temp;
        }

        Map<String,Object> map=new HashMap<>();
        map.put("hcf",a);
        map.put("steps",steps);

        return map;
    }
}
