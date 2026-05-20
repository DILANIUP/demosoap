package com.example.demosoap.endpoint;

import org.springframework.ws.server.endpoint.annotation.Endpoint;
import org.springframework.ws.server.endpoint.annotation.PayloadRoot;
import org.springframework.ws.server.endpoint.annotation.RequestPayload;
import org.springframework.ws.server.endpoint.annotation.ResponsePayload;

import com.example.demosoap.wsdl.GetSaludoRequest;
import com.example.demosoap.wsdl.GetSaludoResponse;

@Endpoint
public class SaludoEndpoint {
    private static final String NAMESPACE_URI = "http://www.example.com/saludo";

    @PayloadRoot(namespace = NAMESPACE_URI, localPart = "getSaludoRequest")

    @ResponsePayload
    public GetSaludoResponse saludar(
            @RequestPayload GetSaludoRequest request) {
        GetSaludoResponse response = new GetSaludoResponse();

        response.setMensaje(
                "Hola " + request.getNombre() +
                        ", tienes " + request.getEdad() + " años" +
                        " y tu correo es " + request.getCorreo());
        return response;
    }
}
