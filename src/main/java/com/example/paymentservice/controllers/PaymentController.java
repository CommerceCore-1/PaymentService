package com.example.paymentservice.controllers;

import com.example.paymentservice.dtos.GeneratePaymentLinkRequestDto;
import com.example.paymentservice.services.IPaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/payment")
public class PaymentController {

    @Autowired
    private IPaymentService paymentService;

    @PostMapping
    public String generatePaymentLinkPage(@RequestBody GeneratePaymentLinkRequestDto generatePaymentLinkRequestDto){
        return paymentService.getPaymentLink(
                generatePaymentLinkRequestDto.getAmount(),
                generatePaymentLinkRequestDto.getOrderId(),
                generatePaymentLinkRequestDto.getPhoneNumber(),
                generatePaymentLinkRequestDto.getName(),
                generatePaymentLinkRequestDto.getEmail()
        );
    }

}
