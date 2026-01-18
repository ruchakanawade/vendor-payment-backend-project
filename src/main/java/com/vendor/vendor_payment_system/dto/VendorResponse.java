package com.vendor.vendor_payment_system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class VendorResponse {

    private Long id;
    private String name;
    private String email;
    private String phone;
    private String status;
}
