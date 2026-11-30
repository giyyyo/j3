import org.xml.sax.helpers.ParserFactory;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.InvalidPathException;
import java.nio.file.Path;
import java.util.List;

public class AddressBookService {
    private final ParserFactory parserFactory;
    private final StatisticService statisticService;

    public AddressBookService(ParserFactory parserFactory, StatisticService statisticService){
        this.parserFactory = parserFactory;
        this.statisticService = statisticService;
    }

    public ProcessingStatistics processFile(String filePath) throws IOException{
        Path path;

        try {
            path = Path.of(filePath);
        } catch (InvalidPathException e){
            throw new IOException("Указан некорректный путь к файлу.");
        }

        if(!Files.exists(path))
            throw new IOException("Файл не найден: " + path);
        if(!Files.isRegularFile(path))
            throw new IOException("Указанный путь не является файлом: " + path);
        if (!Files.isReadable(path))
            throw new IOException("Нет доступа для чтения файла: " + path);

        AddressFileParser parser = parserFactory.createParser(path);
        long startTime = System.nanoTime();
        List<Address> addresses = parser.parse(path);
        ProcessingStatistics result = statisticService.calculate(addresses, 0);

        long recTime = (System.nanoTime() - startTime) / 1_000_000;

        return new ProcessingStatistics(
                result.totalRecords(),
                result.duplicates(),
                result.cities(),
                recTime,
                result.notes()
        );
    }
}
