package com.example.prueba.service;

import org.json.JSONObject;
import org.springframework.stereotype.Service;

import com.placetopay.java_placetopay.PlaceToPay;
import com.placetopay.java_placetopay.Entities.Amount;
import com.placetopay.java_placetopay.Entities.Payment;
import com.placetopay.java_placetopay.Entities.Person;
import com.placetopay.java_placetopay.Entities.Models.RedirectResponse;

import io.micrometer.core.ipc.http.HttpSender.Request;

@Service
public class PaymentService {

    private final PlaceToPay placetoPay;

    public PaymentService(PlaceToPay placetoPay) {
        this.placetoPay = placetoPay;
    }

}
