package com.rewards.userproductservice.controller;

import com.rewards.userproductservice.entity.Vendor;
import com.rewards.userproductservice.service.VendorClientService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
public class VendorController {
    private VendorClientService vendorClientService;
    public VendorController(VendorClientService vendorClientService) {
        this.vendorClientService = vendorClientService;
    }

    @GetMapping("/api/vendor-from-user-service")
    public List<Vendor> getVendorsFromVendorService()
    {
        return vendorClientService.getAllVendors();
    }

}
