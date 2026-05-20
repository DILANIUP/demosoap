package com.example.demosoap.wsdl;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;

@XmlRootElement(
    name = "getSaludoRequest",
    namespace = "http://www.example.com/saludo"
)
@XmlAccessorType(XmlAccessType.FIELD)
public class GetSaludoRequest {
    @XmlElement(
        name = "nombre",
        namespace = "http://www.example.com/saludo",
        required = true
    )
    private String nombre;
    @XmlElement(
        name = "edad",
        namespace = "http://www.example.com/saludo",
        required = true
    )
    private int edad;
    @XmlElement(
        name = "correo",
        namespace = "http://www.example.com/saludo",
        required = true
    )
    private String correo;
    public String getNombre(){
        return nombre;
    }
    public void setNombre(String nombre){
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }
    public void setEdad(int edad) {
        this.edad = edad;
    }
    public String getCorreo() {
        return correo;
    }
    public void setCorreo(String correo) {
        this.correo = correo;
    }
}
