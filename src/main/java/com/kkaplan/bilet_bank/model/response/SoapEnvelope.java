package com.kkaplan.bilet_bank.model.response;

import com.kkaplan.bilet_bank.model.response.dto.SoapBody;

import jakarta.xml.bind.annotation.XmlAccessType;
import jakarta.xml.bind.annotation.XmlAccessorType;
import jakarta.xml.bind.annotation.XmlElement;
import jakarta.xml.bind.annotation.XmlRootElement;
import jakarta.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "", propOrder = { "body" })
@XmlRootElement(name = "soap:Envelope")
public class SoapEnvelope {

    @XmlElement(name = "soap:Body")
    private SoapBody body;

    // Getter & Setter
    public SoapBody getBody() { return body; }
    public void setBody(SoapBody body) { this.body = body; }
}