/*
 * To change this template, choose Tools | Templates
 * and open the template in the editor.
 */
package com.subk.jaxb;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.InputStream;
import javax.xml.bind.JAXBContext;
import javax.xml.bind.JAXBException;
import javax.xml.bind.Marshaller;
import javax.xml.bind.Unmarshaller;

/**
 *
 * @author Ramakrishna
 */
public class JAXBUtil {

    public String convertObjectToXml(Object obj, Class cls) throws JAXBException  {
        JAXBContext jaxbContext = JAXBContext.newInstance(cls);
        Marshaller marshaller = jaxbContext.createMarshaller();
        marshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
        ByteArrayOutputStream bos = new ByteArrayOutputStream();
        marshaller.marshal(obj, bos);
        return new String(bos.toByteArray());
    }

    public Object convertXmlToObject(String xml, Class cls) throws JAXBException {
        JAXBContext jaxbContext = JAXBContext.newInstance(cls);
        Unmarshaller unMarshaller = jaxbContext.createUnmarshaller();
//        unMarshaller.setProperty(Marshaller.JAXB_FORMATTED_OUTPUT, true);
//        unMarshaller.setProperty("jaxb.formatted.output", true);
        return unMarshaller.unmarshal(new ByteArrayInputStream(xml.getBytes()));
    }
    
    public Object convertInputStreamToObject(InputStream xml, Class cls) throws JAXBException {
        JAXBContext jaxbContext = JAXBContext.newInstance(cls);
        Unmarshaller unMarshaller = jaxbContext.createUnmarshaller();
        return unMarshaller.unmarshal(xml);
    }
    
    

}
