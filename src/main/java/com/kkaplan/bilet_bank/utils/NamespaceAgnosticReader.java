package com.kkaplan.bilet_bank.utils;

import javax.xml.stream.XMLStreamReader;
import javax.xml.stream.util.StreamReaderDelegate;

public class NamespaceAgnosticReader extends StreamReaderDelegate {
    public NamespaceAgnosticReader(XMLStreamReader reader) {
        super(reader);
    }

    @Override
    public String getNamespaceURI() {
        return "";
    }
}