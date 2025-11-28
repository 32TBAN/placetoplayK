package com.example.prueba.Controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import com.example.prueba.config.PlacetoPayConfig;
import com.placetopay.java_placetopay.PlaceToPay;
import com.placetopay.java_placetopay.Entities.Amount;
import com.placetopay.java_placetopay.Entities.Payment;
import com.placetopay.java_placetopay.Entities.Models.RedirectInformation;
import com.placetopay.java_placetopay.Entities.Models.RedirectRequest;
import com.placetopay.java_placetopay.Entities.Models.RedirectResponse;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/prueba")
@RequiredArgsConstructor
public class prueba {

    private final PlaceToPay placetoPayClient;

    @GetMapping("/crear")
    public ResponseEntity<?> crearPago() {
        try {
            Payment payment = new Payment(
                    "REF-TEST-001",
                    "Pago de prueba desde Spring Boot",
                    new Amount(null, null, "USD", 10.00f),
                    false,
                    null,
                    null,
                    null,
                    null
            );

            RedirectRequest request = new RedirectRequest(
                null, 
                null,
                payment, 
                null, 
                "http://localhost:8081/prueba/retorno", 
                null, 
                null, 
                "186.46.195.19", 
                "PlacetoPay Sandbox", 
                null, 
                false, 
                false);

            RedirectResponse response = placetoPayClient.request(request);

            if (response.isSuccessful()) {
                System.out.println(response);
                return ResponseEntity.ok(response.getRequestId());
            } else {
                return ResponseEntity
                        .badRequest()
                        .body(response.getStatus().getMessage());
            }

        } catch (Exception e) {
            return ResponseEntity
                    .internalServerError()
                    .body("Error: " + e.getMessage());
        }
    }

    @PostMapping("/obtener")
    public ResponseEntity<?> obtener(@RequestParam String requestId) {
        try {
            // Consulta del estado usando el SDK
            RedirectInformation response = placetoPayClient.query(requestId);

            if (response.isSuccessful()) {
                return ResponseEntity.ok(response.request.getPayer());
            } else {
                return ResponseEntity
                        .badRequest()
                        .body(response.getStatus().getMessage());
            }

        } catch (Exception e) {
            return ResponseEntity
                    .internalServerError()
                    .body("Error consultando el pago: " + e.getMessage());
        }
    }

    @GetMapping("/retorno")
    public ResponseEntity<?> retorno(String requestId) {
        return ResponseEntity.ok("Pago finalizado. RequestID=" + requestId);
    }
}
