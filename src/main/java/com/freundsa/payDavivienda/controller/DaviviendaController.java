package com.freundsa.payDavivienda.controller;

import com.freundsa.payDavivienda.entity.DeleteLinkResponse;
import com.freundsa.payDavivienda.entity.LinkInfoRequest;
import com.freundsa.payDavivienda.entity.LinkInfoResponse;
import com.freundsa.payDavivienda.entity.PaymentLinkRequest;
import com.freundsa.payDavivienda.entity.PaymentLinkResponse;
import com.freundsa.payDavivienda.service.DaviviendaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/davivienda")
public class DaviviendaController {

    @Autowired
    private DaviviendaService daviviendaService;

    @PostMapping("/create-link")
    public PaymentLinkResponse createLink(@RequestBody PaymentLinkRequest request, @RequestHeader("Authorization") String token) {
        return daviviendaService.createPaymentLink(request, token);
    }

    @PostMapping("/link-info")
    public LinkInfoResponse getLinkInfo(@RequestBody LinkInfoRequest request, @RequestHeader("Authorization") String token) {
        return daviviendaService.getLinkInfo(request, token);
    }

    @PostMapping("/delete-link")
    public DeleteLinkResponse deleteLink(@RequestBody LinkInfoRequest request, @RequestHeader("Authorization") String token) {
        return daviviendaService.deletePaymentLink(request, token);
    }
}
