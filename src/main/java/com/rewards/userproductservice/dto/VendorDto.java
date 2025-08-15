package com.rewards.userproductservice.dto;

import com.rewards.userproductservice.entity.Vendor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class VendorDto {
    private long id;
    private String name;
    private String location;

    public Vendor toVendor()
    {
        Vendor vendor = new Vendor();
        vendor.setId(id);
        vendor.setVendorName(name);
        vendor.setVendorAddress(location);
        return vendor;

    }
}
