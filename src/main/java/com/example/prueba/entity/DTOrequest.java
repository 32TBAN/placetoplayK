package com.example.prueba.entity;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
public class DTOrequest {
    private String status;
    private String requestId;
    private String processUrl;
}
