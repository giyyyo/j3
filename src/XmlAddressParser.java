import javax.xml.stream.XMLInputFactory;
import javax.xml.stream.XMLStreamConstants;
import javax.xml.stream.XMLStreamException;
import javax.xml.stream.XMLStreamReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class XmlAddressParser implements AddressFileParser {
    @Override
    public List<Address> parse(Path file) throws IOException{
        List<Address> addresses = new ArrayList<>();
        XMLInputFactory factory = XMLInputFactory.newFactory();
        setProperlyIfSupported(factory, XMLInputFactory.SUPPORT_DTD, false);
        setProperlyIfSupported(factory, "javax.xml.stream.isSupportingExternalEntities", false);

        try (InputStream input = Files.newInputStream(file)){
            XMLStreamReader reader = factory.createXMLStreamReader(input, "UTF-8");
            try {
                while(reader.hasNext()){
                    if (reader.next() == XMLStreamConstants.START_ELEMENT
                    && reader.getLocalName().equals("itam")) {
                        try{
                            addresses.add(new Address(
                                    getAttribute(reader, "city"),
                                    getAttribute(reader, "street"),
                                    Integer.parseInt(getAttribute(reader, "house")),
                                    Integer.parseInt(getAttribute(reader, "floor"))
                            ));
                        } catch (RuntimeException e){
                            throw new IOException("Некорректная XML-запись item: " + e.getMessage(), e);
                        }
                    }
                }
            } finally{
                reader.close();
            }
        } catch (XMLStreamException e){
            throw new IOException("Не удалось прочитать XML: " + e.getMessage(), e);
        }
        return addresses;
    }

    private String getAttribute(XMLStreamReader reader, String name){
        String value = reader.getAttributeValue(null, name);
        if(value == null || value.isBlank())
            throw new IllegalArgumentException("отсутствует атрибут " + name);
        return value;
    }

    private void setProperlyIfSupported(XMLInputFactory factory, String name, Object value){
        try {
            factory.setProperty(name, value);
        } catch (IllegalArgumentException ignored){
        }
    }
}
