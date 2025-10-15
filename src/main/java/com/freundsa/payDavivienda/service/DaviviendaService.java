package com.freundsa.payDavivienda.service;

import com.freundsa.payDavivienda.entity.DeleteLinkResponse;
import com.freundsa.payDavivienda.entity.LinkInfoRequest;
import com.freundsa.payDavivienda.entity.LinkInfoResponse;
import com.freundsa.payDavivienda.entity.PaymentLinkRequest;
import com.freundsa.payDavivienda.entity.PaymentLinkResponse;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;

@Service
public class DaviviendaService {

    private final RestTemplate restTemplate = new RestTemplate();

    public PaymentLinkResponse createPaymentLink(PaymentLinkRequest request, String token) {
        String url = "https://pay.davivienda.com.sv/api/link/create";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        headers.set("Authorization", "Bearer " + token);

        HttpEntity<PaymentLinkRequest> entity = new HttpEntity<>(request, headers);

        ResponseEntity<PaymentLinkResponse> response = restTemplate.exchange(url, HttpMethod.POST, entity, PaymentLinkResponse.class);

        return response.getBody();
    }

    public LinkInfoResponse getLinkInfo(LinkInfoRequest request, String token) {
        String url = "https://pay.davivienda.com.sv/api/link/info";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        headers.set("Authorization", "Bearer " + token);

        HttpEntity<LinkInfoRequest> entity = new HttpEntity<>(request, headers);

        ResponseEntity<LinkInfoResponse> response = restTemplate.exchange(url, HttpMethod.POST, entity, LinkInfoResponse.class);

        return response.getBody();
    }

    public DeleteLinkResponse deletePaymentLink(LinkInfoRequest request, String token) {
        String url = "https://pay.davivienda.com.sv/api/link/delete";

        HttpHeaders headers = new HttpHeaders();
        headers.set("Content-Type", "application/json");
        headers.set("Authorization", "Bearer " + token);

        HttpEntity<LinkInfoRequest> entity = new HttpEntity<>(request, headers);

        ResponseEntity<DeleteLinkResponse> response = restTemplate.exchange(url, HttpMethod.POST, entity, DeleteLinkResponse.class);

        return response.getBody();
    }
}
