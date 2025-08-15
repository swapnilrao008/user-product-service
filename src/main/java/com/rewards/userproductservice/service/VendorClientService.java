package com.rewards.userproductservice.service;

import com.rewards.userproductservice.dto.VendorDto;
import com.rewards.userproductservice.entity.Vendor;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

@Service
public class VendorClientService {
    private RestTemplate restTemplate;
    public VendorClientService(RestTemplate restTemplate) {
        this.restTemplate = restTemplate;
    }

    public List<Vendor> getAllVendors()
    {
        String url = "https://localhost:8082/api/vendors";
        VendorDto[] vendors=restTemplate.getForObject(url, VendorDto[].class);

        List<Vendor> vendor1=new ArrayList<>();
        for(VendorDto vendor:vendors)
        {
            vendor1.add(vendor.toVendor());
        }
        return vendor1;
    }
}
