package com.capg.L1.mock;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

import org.springframework.stereotype.Service;

@Service
public class RideService {

    public List<RideModel> ride = Arrays.asList(
        new RideModel(1,550,true,60),
        new RideModel(2,1000,true,40),
        new RideModel(3,1200,false,60),
        new RideModel(4,440,true,80),
        new RideModel(5,1000,true,20)
    );

    public List<RideModel> surge()
    {
        List<RideModel> res = new ArrayList<>();
        for (RideModel r : ride)
        {
            if(r.isPeaktime() && r.getDemand()>50)
            {
                res.add(r);
            }
        }
        return res;
    }
    
}
