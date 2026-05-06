package com.capg.L1.mock;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/api/rides")
public class RideCOntroller {

    @Autowired
    private RideService ride;

    @GetMapping("/surge")
    public RideResponse surgefun()
    {
        List<RideModel> res = ride.surge();
        return buildresponse(res);
    }

    public RideResponse buildresponse(List<RideModel> ridelist)
    {
        int totalride = ridelist.size();
        int totalamount = 0;
        for(RideModel r : ridelist)
        {
            totalamount += r.getFare();
        }

        return new RideResponse(totalride, totalamount, ridelist);
    }
    
}
