import java.nio.file.Path;
import java.util.Locale;

public class ParserFactory {
    public AddressFileParser createParser(Path file){
        String fileName = file.getFileName().toString().toLowerCase(Locale.ROOT);
        if(fileName.endsWith(".csv")){
            return new ScvAddressParser();
        }
        if(fileName.endsWith(".xml")){
            return new XmlAddressParser();
        }
        throw new IllegalArgumentException("Поддерживаются только файлы с расширением .csv и .xml");
    }
}
