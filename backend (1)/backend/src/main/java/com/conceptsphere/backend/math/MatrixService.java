package com.conceptsphere.backend.math;

import org.springframework.stereotype.Service;
import java.util.*;

@Service
public class MatrixService {

    public Map<String,Object> multiply(int[][] A,int[][] B){

        int n=A.length;
        int m=B[0].length;
        int k=B.length;

        int[][] result=new int[n][m];
        List<String> steps=new ArrayList<>();

        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){

                int sum=0;

                for(int t=0;t<k;t++){
                    steps.add("Multiply A["+i+"]["+t+"] * B["+t+"]["+j+"]");
                    sum+=A[i][t]*B[t][j];
                }

                result[i][j]=sum;
                steps.add("Set C["+i+"]["+j+"] = "+sum);
            }
        }

        Map<String,Object> map=new HashMap<>();
        map.put("result",result);
        map.put("steps",steps);

        return map;
    }
}
