import java.io.BufferedReader;
import java.io.IOError;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CsvAddressParser implements AddressFileParser {
    @Override
    public List<Address> parse(Path file) throws IOException{
        List<Address> addresses = new ArrayList<>();

        try (BufferedReader reader = Files.newBufferedReader(file, StandardCharsets.UTF_8)){
            String header = reader.readLine();
            if(header == null){
                throw new IOException("CSV-файл пустой");
            }
            header = removeBom(header);
            List<String> columns = splitCsvLine(header);
            if(columns.size() < 4
                || !columns.get(0).trim().equalsIgnoreCase("city")
                    || !columns.get(1).trim().equalsIgnoreCase("street")
                    || !columns.get(2).trim().equalsIgnoreCase("house")
                    || !columns.get(3).trim().equalsIgnoreCase("floor")){
                throw new IOException("Неизвестный формат CSV: ожидается заголовок city;street;house;floor");
            }

            String line;
            int lineNumber = 1;
            while((line = reader.readLine()) != null) {
                lineNumber++;
                if(line.isBlank()){
                    continue;
                }
                try{
                    List<String> values = splitCsvLine(line);
                    if(values.size() != 4){
                        throw new IllegalArgumentException("ожидается 4 поля, получено " + values.size());
                    }
                    addresses.add(new Address(values.get(0), values.get(1),
                            Integer.parseInt(values.get(2).trim()),
                            Integer.parseInt(values.get(3).trim())
                    ));
                } catch (RuntimeException e){
                    throw new IOException("Ошибка в CSV, строка " + lineNumber + ": " + e.getMessage(), e);
                }
            }
        }
        return addresses;
    }

    private List<String> splitCsvLine(String line){
        List<String> values = new ArrayList<>();
        StringBuilder value = new StringBuilder();
        boolean insideQuotes = false;

        for(int i=0; i < line.length(); i++){
            char current = line.charAt(i);
            if(current == '"'){
                if(insideQuotes && i+1 < line.length() && line.charAt(i+1) == '"') {
                    value.append('"');
                    i++;
                } else {
                    insideQuotes = !insideQuotes;
                }
            } else if (current == ';' && !insideQuotes){
                values.add(value.toString().trim());
                value.setLength(0);
            } else {
                value.append(current);
            }
        }
         if (insideQuotes){
             throw new IllegalArgumentException("не закрыта кавычка");
         }
         values.add(value.toString().trim());
         return values;
    }

    private String removeBom(String text) {
        return text.startsWith("\uFEFF") ? text.substring(1) : text;
    }
}
