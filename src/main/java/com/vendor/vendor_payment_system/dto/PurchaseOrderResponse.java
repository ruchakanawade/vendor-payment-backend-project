package com.vendor.vendor_payment_system.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PurchaseOrderResponse {

    private Long id;
    private String poNumber;
    private LocalDate poDate;
    private LocalDate dueDate;
    private Double totalAmount;
    private String status;
    private List<PurchaseOrderItemResponse> items;
}